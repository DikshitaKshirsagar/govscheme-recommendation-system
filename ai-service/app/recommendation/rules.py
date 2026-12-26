from app.models.recommend import Profile, Rule


def _education(profile, attribute):
    return getattr(profile.education, attribute) if profile.education else None


def _occupation(profile, attribute):
    return getattr(profile.occupation, attribute) if profile.occupation else None


# Rule field names come from docs/eligibility-rule-fields.md.
FIELD_GETTERS = {
    "userType": lambda p: p.user_type,
    "age": lambda p: p.age,
    "category": lambda p: p.category,
    "stateId": lambda p: p.state_id,
    "districtId": lambda p: p.district_id,
    "talukaId": lambda p: p.taluka_id,
    "localityId": lambda p: p.locality_id,
    "educationLevel": lambda p: _education(p, "education_level"),
    "course": lambda p: _education(p, "course"),
    "occupation": lambda p: _occupation(p, "occupation"),
    "landHoldingAcres": lambda p: _occupation(p, "land_holding_acres"),
    "annualIncome": lambda p: p.income.annual_income if p.income else None,
    "familySize": lambda p: p.family.family_size if p.family else None,
}


def _same(profile_value, rule_value):
    try:
        return float(profile_value) == float(rule_value)
    except (TypeError, ValueError):
        return str(profile_value).strip().lower() == str(rule_value).strip().lower()


def rule_matches(rule: Rule, profile: Profile):
    """True or False, or None when the profile has no value to check."""
    getter = FIELD_GETTERS.get(rule.field)
    value = getter(profile) if getter else None
    if value is None:
        return None
    if rule.operator == "=":
        return _same(value, rule.value)
    if rule.operator == "IN":
        return any(_same(value, item) for item in rule.value.split(","))
    try:
        number, limit = float(value), float(rule.value)
    except (TypeError, ValueError):
        return None
    return number >= limit if rule.operator == ">=" else number <= limit
