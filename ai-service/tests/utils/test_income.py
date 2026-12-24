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


def test_should_not_be_more_than_means_maximum():
    assert parse_income_rule("Income should not be more than 8 Lakhs") == ("<=", 800000)


def test_trailing_slash_dash_is_ignored():
    assert parse_income_rule("Income should not exceed Rs. 2,50,000/-") == ("<=", 250000)


def test_finds_the_income_sentence_in_a_paragraph():
    from app.utils.income import extract_income_rule

    text = ("Applicant must be a woman, aged between 21-65 years. Annual income of "
            "the family should not exceed Rs. 2,50,000/-. No family member should "
            "be an income tax payer.")

    assert extract_income_rule(text) == ("<=", 250000)


def test_paragraph_without_income_gives_none():
    from app.utils.income import extract_income_rule

    assert extract_income_rule("Must be a beneficiary of PM-KISAN.") is None
