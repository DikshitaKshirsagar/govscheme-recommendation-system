# Ranking weights (starting values)

relevanceScore = sum of weight x factor. All factors are between 0 and 1.

| Factor | Weight | Why |
|---|---|---|
| similarity | 0.40 | How close the scheme text is to the profile text. The strongest signal, but not the only one. |
| role_match | 0.15 | The scheme has a rule for the user's type or occupation and the user meets it. |
| education_match | 0.15 | The scheme has an education or course rule and the user meets it. |
| location_match | 0.15 | The scheme is limited to the user's district (1.0) or state (0.5). |
| category_relevance | 0.15 | How well the scheme category suits the user type. |

A factor is 0 when there is no evidence, never negative.
The relevance score is a ranking score. It is not a probability of getting a benefit.
These weights will be tuned on Days 62-64 using the evaluation set.
