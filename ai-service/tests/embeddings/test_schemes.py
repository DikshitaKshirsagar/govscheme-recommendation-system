from app.embeddings.schemes import embed_schemes
from app.models.recommend import SchemeSummary


def make(scheme_id, name):
    return SchemeSummary(id=scheme_id, name=name, description="Help", category="Education")


def test_returns_one_vector_per_scheme_id():
    vectors = embed_schemes([make(1, "Scholarship"), make(7, "Fee support")])

    assert set(vectors) == {1, 7}
    assert vectors[1].shape == (384,)


def test_empty_list_gives_empty_result():
    assert embed_schemes([]) == {}
