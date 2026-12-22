from app.models.recommend import SchemeSummary
from app.utils.text import clean_text

# One template, so every scheme is turned into text the same way.
SCHEME_TEMPLATE = "Category: {category}. {name}. {description}"


def build_scheme_text(scheme: SchemeSummary) -> str:
    text = SCHEME_TEMPLATE.format(
        category=scheme.category,
        name=clean_text(scheme.name),
        description=clean_text(scheme.description),
    )
    return text.strip()
