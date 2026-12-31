from fastapi.testclient import TestClient

from app.main import app

client = TestClient(app)


def scheme(scheme_id, category="Education", **extra):
    return {"id": scheme_id, "name": f"Scheme {scheme_id}", "description": "Help for people",
            "category": category, "rules": [], "stateIds": [], "districtIds": [], **extra}


def post(profile, schemes):
    return client.post("/ai/recommend", json={"profile": profile, "schemes": schemes})


def test_ranks_schemes_best_first():
    response = post({"userType": "STUDENT", "age": 20},
                    [scheme(1, "Other"), scheme(2, "Education"), scheme(3, "Financial Assistance")])

    assert response.status_code == 200
    results = response.json()["results"]
    scores = [item["relevanceScore"] for item in results]
    assert scores == sorted(scores, reverse=True)
    assert {item["id"] for item in results} == {1, 2, 3}
    assert all(0 <= score <= 1 for score in scores)
    assert all(item["explanation"] == [] for item in results)


def test_accepts_the_agreed_rules_format():
    rules = [{"field": "userType", "operator": "=", "value": "STUDENT", "logicalGroup": 1}]

    response = post({"userType": "STUDENT"}, [scheme(1, rules=rules, stateIds=[1], districtIds=[10])])

    assert response.status_code == 200


def test_empty_scheme_list_returns_empty_results():
    response = post({"userType": "FARMER"}, [])

    assert response.status_code == 200
    assert response.json() == {"results": []}


def test_sparse_profile_still_works():
    response = post({"userType": "OTHER"}, [scheme(1)])

    assert response.status_code == 200
    assert len(response.json()["results"]) == 1


def test_invalid_request_gets_a_clear_422():
    response = post({"userType": "ALIEN"}, [scheme(1)])

    assert response.status_code == 422


def test_pipeline_failure_gives_a_clean_500(monkeypatch):
    def broken(schemes, profile):
        raise RuntimeError("model exploded")

    monkeypatch.setattr("app.api.recommend.rank", broken)

    response = post({"userType": "STUDENT"}, [scheme(1)])

    assert response.status_code == 500
    assert response.json() == {"detail": "Ranking failed. Please try again later."}
