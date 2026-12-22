import numpy as np

from app.embeddings.representation import build_scheme_text
from app.embeddings.service import get_embedding_service
from app.models.recommend import SchemeSummary


def embed_schemes(schemes: list[SchemeSummary]) -> dict[int, np.ndarray]:
    """Embed all schemes in one batch. Returns {scheme_id: vector}."""
    texts = [build_scheme_text(scheme) for scheme in schemes]
    vectors = get_embedding_service().embed_many(texts)
    return {scheme.id: vector for scheme, vector in zip(schemes, vectors)}
