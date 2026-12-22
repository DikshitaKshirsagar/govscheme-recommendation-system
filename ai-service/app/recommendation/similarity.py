import numpy as np
from sklearn.metrics.pairwise import cosine_similarity


def similarity_scores(profile_vector: np.ndarray, scheme_vectors: np.ndarray) -> np.ndarray:
    """Cosine similarity of the profile against every scheme, between 0 and 1."""
    if len(scheme_vectors) == 0:
        return np.empty(0)
    scores = cosine_similarity(profile_vector.reshape(1, -1), scheme_vectors)[0]
    return np.clip(scores, 0.0, 1.0)
