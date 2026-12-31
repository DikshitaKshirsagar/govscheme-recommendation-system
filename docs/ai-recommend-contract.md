# AI service contract: POST /ai/recommend

Frozen on 28 December 2026 by Dev 1 and Dev 3. The Java classes are `AiRecommendRequest` and `AiRecommendResponse` in the backend.
Any change needs both developers to agree and this file to be updated in the same pull request.

## Request

```json
{
  "profile": {
    "userType": "STUDENT",
    "age": 20,
    "stateId": 1,
    "districtId": 10,
    "talukaId": null,
    "localityId": null,
    "education": { "educationLevel": "GRADUATE", "course": "Computer Science" },
    "occupation": { "occupation": null, "landHoldingAcres": null },
    "income": { "annualIncome": 200000 },
    "family": { "familySize": 4 }
  },
  "schemes": [
    {
      "id": 1,
      "name": "Scheme name",
      "description": "Scheme description",
      "category": "Education",
      "rules": [
        { "field": "userType", "operator": "=", "value": "STUDENT", "logicalGroup": 1 }
      ],
      "stateIds": [1],
      "districtIds": []
    }
  ]
}
```

- Every profile field except `userType` can be `null`. `education`, `occupation`, `income` and `family` can be `null` as a whole.
- `schemes` only contains schemes the user is already eligible for (or may be, when `needsMoreInfo` is true).
- `rules`, `stateIds` and `districtIds` are always present, as empty lists when there is nothing.
- `rules`: rules with the same `logicalGroup` are AND, different groups are OR. `operator` is one of `>=`, `<=`, `=`, `IN`. `value` is always text.
- `stateIds` empty means the scheme is available in every state. `districtIds` empty means the whole state(s).

## Fields that are deliberately NOT sent

gender, category, maritalStatus, residenceArea, rationCardType, disabilityPercentage, belongsToMinority, dateOfBirth.
They are sensitive and the AI service does not need them: the backend's eligibility rules already handle them.
A backend test fails if any of them is added to the request.

## Response

```json
{
  "results": [
    { "id": 1, "relevanceScore": 0.82, "explanation": ["Matches your education level"] }
  ]
}
```

- `relevanceScore` is a number from 0 to 1. It says how well a scheme fits the profile. It is not a probability of approval.
- `results` is sorted by `relevanceScore`, best match first. `explanation` is always present, possibly empty.
- `id` is the id that was sent. A scheme that is missing from `results` is kept by the backend without a score.

## Rules for logs

The AI service never writes a profile to its logs, only counts and timings. The backend logs only error messages.

## Failure behaviour

The backend uses a 2 second connect timeout and a 3 second read timeout, retries once, and if the AI service still fails it returns the eligible schemes without scores.