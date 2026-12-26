from app.models.recommend import Profile, SchemeSummary
from app.recommendation.rules import rule_matches

# How well each scheme category suits each kind of user (0 to 1).
CATEGORY_FIT = {
    "STUDENT": {"education": 1.0, "financial assistance": 0.5},
    "FARMER": {"financial assistance": 1.0, "employment": 0.5},
    "OTHER": {"employment": 1.0, "financial assistance": 0.5},
}


def _has_matching_rule(scheme: SchemeSummary, profile: Profile, fields: set) -> float:
    for rule in scheme.rules:
        if rule.field in fields and rule_matches(rule, profile) is True:
            return 1.0
    return 0.0


def education_match(scheme: SchemeSummary, profile: Profile) -> float:
    return _has_matching_rule(scheme, profile, {"educationLevel", "course"})


def role_match(scheme: SchemeSummary, profile: Profile) -> float:
    return _has_matching_rule(scheme, profile, {"userType", "occupation"})


def location_match(scheme: SchemeSummary, profile: Profile) -> float:
    """1.0 for a district match, 0.5 for a state match, 0 when there is no evidence."""
    if profile.district_id in scheme.district_ids:
        return 1.0
    if profile.state_id in scheme.state_ids:
        return 0.5
    return 0.0


def category_relevance(scheme: SchemeSummary, profile: Profile) -> float:
    return CATEGORY_FIT[profile.user_type].get(scheme.category.strip().lower(), 0.0)
