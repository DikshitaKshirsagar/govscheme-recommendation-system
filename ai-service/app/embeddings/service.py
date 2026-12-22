from functools import lru_cache

import numpy as np
from sentence_transformers import SentenceTransformer

MODEL_NAME = "all-MiniLM-L6-v2"
VECTOR_SIZE = 384


class EmbeddingService:
    def __init__(self):
        self.model = SentenceTransformer(MODEL_NAME)

    def embed(self, text: str) -> np.ndarray:
        return self.model.encode(text, convert_to_numpy=True)

    def embed_many(self, texts: list[str]) -> np.ndarray:
        """Embed many texts in one call. Returns one row per text."""
        if not texts:
            return np.empty((0, VECTOR_SIZE))
        return self.model.encode(texts, convert_to_numpy=True)


@lru_cache(maxsize=1)
def get_embedding_service() -> EmbeddingService:
    """Load the model on first use, then reuse the same instance."""
    return EmbeddingService()
