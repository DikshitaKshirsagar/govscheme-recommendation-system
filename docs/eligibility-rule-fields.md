# Eligibility rule fields

Table: `scheme_eligibility_rules`. Updated 28 December 2026 for profile v2 (see `profile-fields-v2.md`).

| Column | Meaning |
|---|---|
| id | Rule id |
| scheme_id | The scheme this rule belongs to |
| field | Profile field to check (must be one of the names below) |
| operator | One of: `>=`  `<=`  `=`  `IN` |
| rule_value | Value to compare with. For `IN`, a comma-separated list, e.g. `SC,ST` |
| logical_group | Rules in the same group must ALL match (AND). A scheme is eligible if ANY group matches (OR) |

## Valid field names

| field | Type | Allowed operators | Allowed values / notes |
|---|---|---|---|
| userType | text | `=`  `IN` | STUDENT, FARMER, OTHER |
| age | number | `>=`  `<=`  `=`  `IN` | Computed from the date of birth |
| gender | text | `=`  `IN` | MALE, FEMALE, OTHER |
| category | text | `=`  `IN` | GENERAL, EWS, SEBC, SC, ST, VJNT, OBC, SBC |
| maritalStatus | text | `=`  `IN` | SINGLE, MARRIED, WIDOWED, DIVORCED_OR_SEPARATED |
| residenceArea | text | `=`  `IN` | RURAL, URBAN |
| rationCardType | text | `=`  `IN` | ANTYODAYA, BPL, APL, NONE |
| disabilityPercentage | number | `>=`  `<=`  `=`  `IN` | 0 to 100. 0 means no disability |
| belongsToMinority | text | `=`  `IN` | YES, NO |
| educationLevel | text | `=`  `IN` | CLASS_1_TO_7, CLASS_8, CLASS_9_TO_10, CLASS_11_TO_12, DIPLOMA_ITI, GRADUATE, POST_GRADUATE, DOCTORATE |
| course | text | `=`  `IN` | Free text |
| occupation | text | `=`  `IN` | FARMER, FARM_LABOURER, UNORGANISED_WORKER, ARTISAN, STREET_VENDOR, FISHERMAN, SELF_EMPLOYED, SALARIED, HOMEMAKER, UNEMPLOYED, RETIRED, OTHER |
| landHoldingAcres | number | `>=`  `<=`  `=`  `IN` | |
| annualIncome | number | `>=`  `<=`  `=`  `IN` | Family income per year, in rupees |
| familySize | number | `>=`  `<=`  `=`  `IN` | |
| stateId | id | `=`  `IN` | From the locations API |
| districtId | id | `=`  `IN` | |
| talukaId | id | `=`  `IN` | |
| localityId | id | `=`  `IN` | |

## Rules of the model

- A rule with a `field` not in this list is invalid and never matches.
- `>=` and `<=` are only valid for number fields.
- Text comparison is not case-sensitive, but write values in UPPER_CASE exactly as listed.
- If the profile has no value for the field, the rule result is MISSING_DATA, not NO_MATCH.
- A scheme with no rules has no extra conditions.
- A rule value that is not in the allowed list never matches. Dev 4's seed validator test checks this.