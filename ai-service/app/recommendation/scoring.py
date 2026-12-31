from app.models.recommend import Profile, SchemeSummary
from app.recommendation.factors import (
    category_relevance, education_match, location_match, role_match)

# Starting weights. They must add up to 1. See docs/ranking-weights.md.
WEIGHTS = {
    "similarity": 0.40,
    "role_match": 0.15,
    "education_match": 0.15,
    "location_match": 0.15,
    "category_relevance": 0.15,
}

FACTOR_FUNCTIONS = {
    "role_match": role_match,
    "education_match": education_match,
    "location_match": location_match,
    "category_relevance": category_relevance,
}


def compute_factors(scheme: SchemeSummary, profile: Profile) -> dict[str, float]:
    return {name: function(scheme, profile) for name, function in FACTOR_FUNCTIONS.items()}


def relevance_score(similarity: float, factors: dict[str, float]) -> float:
    """The one formula that combines everything into a score between 0 and 1."""
    total = WEIGHTS["similarity"] * similarity
    total += sum(WEIGHTS[name] * value for name, value in factors.items())
    return round(min(max(total, 0.0), 1.0), 4)
