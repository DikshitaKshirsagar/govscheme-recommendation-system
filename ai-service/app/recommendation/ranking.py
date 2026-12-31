from dataclasses import dataclass

import numpy as np

from app.embeddings.profile import embed_profile
from app.embeddings.schemes import embed_schemes
from app.models.recommend import Profile, SchemeSummary
from app.recommendation.scoring import compute_factors, relevance_score
from app.recommendation.similarity import similarity_scores


@dataclass
class ScoredScheme:
    scheme_id: int
    relevance_score: float
    similarity: float
    factors: dict


def rank_with_similarity(schemes: list[SchemeSummary], profile: Profile,
                         similarities: dict[int, float]) -> list[ScoredScheme]:
    """Score every scheme and sort best first. Ties are ordered by scheme id."""
    scored = []
    for scheme in schemes:
        similarity = float(similarities.get(scheme.id, 0.0))
        factors = compute_factors(scheme, profile)
        scored.append(ScoredScheme(scheme.id, relevance_score(similarity, factors),
                                   round(similarity, 4), factors))
    return sorted(scored, key=lambda item: (-item.relevance_score, item.scheme_id))


def rank(schemes: list[SchemeSummary], profile: Profile) -> list[ScoredScheme]:
    if not schemes:
        return []
    vectors = embed_schemes(schemes)
    matrix = np.array([vectors[scheme.id] for scheme in schemes])
    scores = similarity_scores(embed_profile(profile), matrix)
    similarities = {scheme.id: score for scheme, score in zip(schemes, scores)}
    return rank_with_similarity(schemes, profile, similarities)
