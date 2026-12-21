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
