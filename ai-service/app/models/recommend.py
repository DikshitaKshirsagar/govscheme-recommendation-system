"""Request and response models for POST /ai/recommend.

The field names match the Java backend (AiRecommendRequest / AiRecommendResponse).
JSON uses camelCase (userType); the Python code uses snake_case (user_type).

Pydantic checks every request against these rules. A request that breaks one
is rejected with a clear 422 error, before any AI work starts.
"""

from typing import Literal

from pydantic import BaseModel, ConfigDict, Field
from pydantic.alias_generators import to_camel


class CamelModel(BaseModel):
    """Base class: reads and writes camelCase JSON, but Python code uses snake_case."""

    model_config = ConfigDict(alias_generator=to_camel, populate_by_name=True)


# ---------- the user's profile ----------

class Education(CamelModel):
    education_level: str | None = Field(default=None, max_length=50)
    course: str | None = Field(default=None, max_length=100)


class Occupation(CamelModel):
    occupation: str | None = Field(default=None, max_length=100)
    land_holding_acres: float | None = Field(default=None, ge=0)


class Income(CamelModel):
    annual_income: float | None = Field(default=None, ge=0)


class Family(CamelModel):
    family_size: int | None = Field(default=None, ge=1, le=50)


class Profile(CamelModel):
    user_type: Literal["STUDENT", "FARMER", "OTHER"]
    age: int | None = Field(default=None, ge=0, le=120)
    category: str | None = Field(default=None, max_length=30)
    state_id: int | None = Field(default=None, gt=0)
    district_id: int | None = Field(default=None, gt=0)
    taluka_id: int | None = Field(default=None, gt=0)
    locality_id: int | None = Field(default=None, gt=0)
    education: Education | None = None
    occupation: Occupation | None = None
    income: Income | None = None
    family: Family | None = None


# ---------- request ----------

class Rule(CamelModel):
    """One eligibility rule. The value is always text."""

    field: str
    operator: Literal[">=", "<=", "=", "IN"]
    value: str
    logical_group: int = 1


class SchemeSummary(CamelModel):
    """The small part of a scheme that is needed for ranking."""

    id: int
    name: str = Field(min_length=1, max_length=200)
    description: str = Field(max_length=4000)
    category: str = Field(min_length=1, max_length=50)
    rules: list[Rule] = Field(default_factory=list)
    state_ids: list[int] = Field(default_factory=list)
    district_ids: list[int] = Field(default_factory=list)


class RecommendRequest(CamelModel):
    profile: Profile
    schemes: list[SchemeSummary] = Field(max_length=500)


# ---------- response ----------

class RankedScheme(CamelModel):
    id: int
    relevance_score: float = Field(ge=0, le=1)
    explanation: list[str] = Field(default_factory=list)


class RecommendResponse(CamelModel):
    """Schemes sorted by relevance, best match first."""

    results: list[RankedScheme]
