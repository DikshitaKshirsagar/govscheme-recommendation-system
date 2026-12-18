# GET /api/v1/schemes/eligible

Returns the schemes the logged-in user may qualify for.
Needs the header: `Authorization: Bearer <token>`

## Response 200

A list. It is an empty list `[]` when nothing matches (this is not an error).

```json
[
  {
    "id": 1,
    "name": "Student Scholarship",
    "description": "Fee support for students",
    "category": "Education",
    "status": "ACTIVE",
    "applicationDeadline": null,
    "needsMoreInfo": false,
    "missingFields": [],
    "matchReasons": [
      "User type: STUDENT matches the requirement",
      "Age: 20 meets the minimum of 18"
    ]
  }
]
```

| Field | Meaning |
|---|---|
| id, name, description, category | Scheme details |
| status | `ACTIVE` or `EXPIRING_SOON` (only public schemes are returned) |
| applicationDeadline | Date (`2026-12-31`) or `null` |
| needsMoreInfo | `true` if the profile lacks data needed to decide |
| missingFields | Profile fields the user should fill in (empty unless needsMoreInfo is true) |
| matchReasons | Plain-language reasons the user qualifies (empty if needsMoreInfo is true) |

A scheme with `needsMoreInfo: true` must still be shown to the user. It is never hidden.

## Errors

| Status | When |
|---|---|
| 401 | Missing, expired or invalid token |
| 404 | The user has not saved a profile yet |

Field names in `missingFields` use the profile field names, for example `annualIncome`, `districtId`, `landHoldingAcres`.

Note: this list has no `relevanceScore` or `explanation` yet. Those are added by `GET /api/v1/recommendations`.