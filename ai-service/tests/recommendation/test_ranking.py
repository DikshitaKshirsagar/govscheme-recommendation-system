import pytest

from app.models.recommend import Profile, SchemeSummary
from app.recommendation.ranking import rank, rank_with_similarity
from app.recommendation.scoring import WEIGHTS, relevance_score

STUDENT = Profile.model_validate({"userType": "STUDENT", "stateId": 1, "districtId": 10})


def scheme(scheme_id, category="Financial Assistance", rules=(), district_ids=()):
    return SchemeSummary.model_validate({
        "id": scheme_id, "name": f"Scheme {scheme_id}", "description": "Help",
        "category": category, "rules": list(rules), "districtIds": list(district_ids)})


def test_weights_add_up_to_one():
    assert sum(WEIGHTS.values()) == pytest.approx(1.0)


def test_score_is_the_weighted_sum():
    factors = {"role_match": 1.0, "education_match": 0.0,
               "location_match": 0.5, "category_relevance": 1.0}

    assert relevance_score(0.5, factors) == pytest.approx(0.2 + 0.15 + 0.075 + 0.15)


def test_hand_checked_order_and_breakdown():
    matching = scheme(1, "Education", [
        {"field": "userType", "operator": "=", "value": "STUDENT"},
        {"field": "educationLevel", "operator": "=", "value": "graduation"}], [10])
    plain = scheme(2)

    ranked = rank_with_similarity([plain, matching], STUDENT, {1: 0.5, 2: 0.9})

    assert [item.scheme_id for item in ranked] == [1, 2]
    assert ranked[0].relevance_score == pytest.approx(0.2 + 0.15 + 0.15 + 0.15)
    assert ranked[1].relevance_score == pytest.approx(0.36 + 0.075)
    assert ranked[0].factors["role_match"] == 1.0


def test_ties_are_ordered_by_scheme_id():
    ranked = rank_with_similarity([scheme(5), scheme(2), scheme(9)], STUDENT,
                                  {2: 0.4, 5: 0.4, 9: 0.4})

    assert [item.scheme_id for item in ranked] == [2, 5, 9]


def test_rank_sorts_best_first_with_the_real_pipeline():
    ranked = rank([scheme(1), scheme(2, "Education")], STUDENT)

    scores = [item.relevance_score for item in ranked]
    assert scores == sorted(scores, reverse=True)
    assert {item.scheme_id for item in ranked} == {1, 2}


def test_rank_with_no_schemes_is_empty():
    assert rank([], STUDENT) == []
