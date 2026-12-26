import pytest

from app.models.recommend import Profile, Rule
from app.recommendation.rules import rule_matches

PROFILE = Profile.model_validate({
    "userType": "STUDENT", "age": 21, "category": "OBC", "income": {"annualIncome": 150000}})


def make(field, operator, value):
    return Rule(field=field, operator=operator, value=value)


@pytest.mark.parametrize("rule, expected", [
    (make("annualIncome", "<=", "250000"), True),
    (make("annualIncome", ">=", "250000"), False),
    (make("age", "=", "21"), True),
    (make("category", "IN", "sc, st, obc"), True),
    (make("category", "=", "General"), False),
    (make("annualIncome", "<=", "abc"), None),
    (make("landHoldingAcres", ">=", "1"), None),
    (make("unknownField", "=", "x"), None),
])
def test_rule_matches(rule, expected):
    assert rule_matches(rule, PROFILE) is expected
