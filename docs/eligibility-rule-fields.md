# Eligibility rule fields

Table: `scheme_eligibility_rules`

| Column | Meaning |
|---|---|
| id | Rule id |
| scheme_id | The scheme this rule belongs to |
| field | Profile field to check (must be one of the names below) |
| operator | One of: `>=`  `<=`  `=`  `IN` |
| rule_value | Value to compare with. For `IN`, a comma-separated list, e.g. `GENERAL,OBC` |
| logical_group | Rules in the same group must ALL match (AND). A scheme is eligible if ANY group matches (OR) |

## Valid field names

These names match the fields of the profile API (`ProfileRequest`).

| field | Type | Allowed operators | Notes |
|---|---|---|---|
| userType | text | `=`  `IN` | STUDENT, FARMER or OTHER |
| age | number | `>=`  `<=`  `=`  `IN` | |
| category | text | `=`  `IN` | e.g. GENERAL, OBC |
| stateId | id | `=`  `IN` | |
| districtId | id | `=`  `IN` | |
| talukaId | id | `=`  `IN` | |
| localityId | id | `=`  `IN` | |
| educationLevel | text | `=`  `IN` | from profile.education |
| course | text | `=`  `IN` | from profile.education |
| occupation | text | `=`  `IN` | from profile.occupation |
| landHoldingAcres | number | `>=`  `<=`  `=`  `IN` | from profile.occupation |
| annualIncome | number | `>=`  `<=`  `=`  `IN` | from profile.income |
| familySize | number | `>=`  `<=`  `=`  `IN` | from profile.family |

## Rules of the model

- A rule with a `field` not in this list is invalid.
- `>=` and `<=` are only valid for number fields.
- Text comparison is not case-sensitive.
- If the profile has no value for the field, the rule result is MISSING_DATA, not NO_MATCH.
- A scheme with no rules has no extra conditions.