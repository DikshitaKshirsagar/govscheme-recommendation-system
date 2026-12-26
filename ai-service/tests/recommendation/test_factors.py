from app.models.recommend import Profile, SchemeSummary
from app.recommendation.factors import (
    category_relevance, education_match, location_match, role_match)


def scheme(category="Education", rules=(), state_ids=(), district_ids=()):
    return SchemeSummary.model_validate({
        "id": 1, "name": "Test", "description": "x", "category": category,
        "rules": list(rules), "stateIds": list(state_ids), "districtIds": list(district_ids)})


def rule(field, operator, value):
    return {"field": field, "operator": operator, "value": value, "logicalGroup": 1}


STUDENT = Profile.model_validate({
    "userType": "STUDENT", "stateId": 1, "districtId": 10,
    "education": {"educationLevel": "graduation"}})


def test_role_match_when_rule_fits_the_user_type():
    assert role_match(scheme(rules=[rule("userType", "=", "student")]), STUDENT) == 1.0


def test_role_match_zero_when_rule_names_another_type():
    assert role_match(scheme(rules=[rule("userType", "=", "FARMER")]), STUDENT) == 0.0


def test_role_match_zero_when_scheme_has_no_rules():
    assert role_match(scheme(), STUDENT) == 0.0


def test_education_match_with_in_operator():
    rules = [rule("educationLevel", "IN", "graduation, postgraduate")]

    assert education_match(scheme(rules=rules), STUDENT) == 1.0


def test_education_match_is_zero_when_profile_value_is_missing():
    profile = Profile.model_validate({"userType": "STUDENT"})

    assert education_match(scheme(rules=[rule("educationLevel", "=", "graduation")]), profile) == 0.0


def test_location_match_district_beats_state():
    assert location_match(scheme(state_ids=[1], district_ids=[10]), STUDENT) == 1.0
    assert location_match(scheme(state_ids=[1]), STUDENT) == 0.5


def test_location_match_zero_without_restriction_or_profile_location():
    assert location_match(scheme(), STUDENT) == 0.0
    assert location_match(scheme(state_ids=[1]), Profile(user_type="STUDENT")) == 0.0


def test_category_relevance_by_user_type():
    assert category_relevance(scheme(category="Education"), STUDENT) == 1.0
    assert category_relevance(scheme(category="Financial Assistance"), STUDENT) == 0.5
    assert category_relevance(scheme(category="Other"), STUDENT) == 0.0
