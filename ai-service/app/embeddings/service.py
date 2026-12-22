from functools import lru_cache

import numpy as np
from sentence_transformers import SentenceTransformer

MODEL_NAME = "all-MiniLM-L6-v2"


class EmbeddingService:
    def __init__(self):
        self.model = SentenceTransformer(MODEL_NAME)

    def embed(self, text: str) -> np.ndarray:
        return self.model.encode(text, convert_to_numpy=True)


@lru_cache(maxsize=1)
def get_embedding_service() -> EmbeddingService:
    """Load the model on first use, then reuse the same instance."""
    return EmbeddingService()
