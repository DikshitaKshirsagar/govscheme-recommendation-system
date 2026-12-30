import pytest
from pydantic import ValidationError
from app.models.recommend import RecommendRequest


def make(user_type):
    return {"profile": {"userType": user_type}, "schemes": []}


def test_accepts_valid_request():
    request = RecommendRequest.model_validate(make("STUDENT"))
    assert request.profile.user_type == "STUDENT"


def test_rejects_unknown_user_type():
    with pytest.raises(ValidationError):
        RecommendRequest.model_validate(make("ALIEN"))


def test_unknown_profile_and_scheme_fields_are_ignored():
    request = RecommendRequest.model_validate({
        "profile": {"userType": "OTHER", "gender": "FEMALE", "dateOfBirth": "2000-01-01",
                    "belongsToMinority": True},
        "schemes": [{"id": 1, "name": "A", "description": "x", "category": "Education",
                     "someNewField": 1}],
    })

    assert request.profile.user_type == "OTHER"
    assert request.schemes[0].rules == []
