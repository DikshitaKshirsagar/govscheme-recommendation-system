import re

MULTIPLIERS = {"lakh": 100_000, "lakhs": 100_000, "lac": 100_000,
               "crore": 10_000_000, "crores": 10_000_000}

AMOUNT = re.compile(
    r"(?<![\w.,-])(?:(?:rs\.?|inr|\u20b9)\s*)?(\d+(?:,\d+)*(?:\.\d+)?)"
    r"(?:\s*(lakhs?|lac|crores?)\b)?"
)

# "not more than" and "not be more than" must not also match the minimum list.
MAX_PHRASES = (r"not (?:be )?(?:more than|exceed(?:ing)?)|up ?to|below|"
               r"(?<!not )(?<!not be )less than|maximum")
MIN_PHRASES = (r"not (?:be )?less than|at least|minimum|"
               r"(?<!not )(?<!not be )more than|above")

# Split into sentences without breaking "Rs. 2,50,000" at its full stop.
SENTENCE_SPLIT = re.compile(r"(?<!\bRs)(?<!\brs)\.\s+(?=[A-Z])")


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


def extract_income_rule(eligibility_text):
    """Find the income sentence in a paragraph of eligibility text and parse it."""
    for sentence in SENTENCE_SPLIT.split(eligibility_text or ""):
        if "income" in sentence.lower() and "tax" not in sentence.lower():
            rule = parse_income_rule(sentence)
            if rule:
                return rule
    return None
