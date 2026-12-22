from app.embeddings.service import get_embedding_service


def test_service_is_loaded_once():
    assert get_embedding_service() is get_embedding_service()


def test_embed_returns_384_numbers():
    vector = get_embedding_service().embed("Scholarship for students")

    assert vector.shape == (384,)
