import re

MULTIPLIERS = {"lakh": 100_000, "lakhs": 100_000, "lac": 100_000,
               "crore": 10_000_000, "crores": 10_000_000}

AMOUNT = re.compile(
    r"(?<![\w.,-])(?:(?:rs\.?|inr|\u20b9)\s*)?(\d+(?:,\d+)*(?:\.\d+)?)"
    r"(?:\s*(lakhs?|lac|crores?)\b)?"
)

# "not more than" and "not less than" must not match both lists.
MAX_PHRASES = r"not exceed|not more than|up ?to|below|(?<!not )less than|maximum"
MIN_PHRASES = r"not less than|at least|minimum|(?<!not )more than|above"


def parse_income_rule(text):
    """Return (operator, rupees), or None when the text is unclear."""
    if not text:
        return None
    text = text.lower()
    amounts = AMOUNT.findall(text)
    is_max = re.search(MAX_PHRASES, text) is not None
    is_min = re.search(MIN_PHRASES, text) is not None
    if len(amounts) != 1 or is_max == is_min:
        return None
    number, unit = amounts[0]
    value = float(number.replace(",", "")) * MULTIPLIERS.get(unit, 1)
    return ("<=" if is_max else ">=", round(value))
