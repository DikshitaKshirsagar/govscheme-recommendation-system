import pytest
from app.utils.income import parse_income_rule


@pytest.mark.parametrize("text, expected", [
    ("Income should not exceed Rs. 2.5 lakh", ("<=", 250000)),
    ("Annual income up to \u20b92,50,000", ("<=", 250000)),
    ("Not more than INR 8 lakhs", ("<=", 800000)),
    ("At least Rs 50,000", (">=", 50000)),
    ("Turnover above 1 crore", (">=", 10000000)),
    ("Not less than 100000", (">=", 100000)),
])
def test_reads_income_rules(text, expected):
    assert parse_income_rule(text) == expected


@pytest.mark.parametrize("text", [
    "", None, "Low income families", "Rs 2 lakh",
    "up to -5000", "at least 1 lakh and up to 3 lakh",
])
def test_returns_none_when_unclear(text):
    assert parse_income_rule(text) is None
