# Profile fields v2

Status: approved 28 December 2026. This is the contract for the backend, the frontend (Dev 2) and the AI service (Dev 3).

Rules for every field:
- All fields except `userType` are **optional**. A missing value means "needs more information", never "not eligible".
- Fixed lists are written in UPPER_CASE exactly as shown. The API rejects anything else with a 400 error.
- Sensitive data (gender, category, disability, ration card, minority) is never written to the logs.

## Profile (POST/GET /api/v1/profile)

| JSON field | Type | Allowed values | Notes |
|---|---|---|---|
| userType | text | STUDENT, FARMER, OTHER | **Required** |
| dateOfBirth | date `yyyy-MM-dd` | not in the future, not before 1900 | The server computes `age` from it. `age` is returned but not accepted |
| gender | text | MALE, FEMALE, OTHER | |
| category | text | GENERAL, EWS, SEBC, SC, ST, VJNT, OBC, SBC | Social category |
| maritalStatus | text | SINGLE, MARRIED, WIDOWED, DIVORCED_OR_SEPARATED | |
| residenceArea | text | RURAL, URBAN | |
| rationCardType | text | ANTYODAYA, BPL, APL, NONE | |
| disabilityPercentage | whole number | 0 to 100 | 0 means no disability. Most schemes need 40 or more |
| belongsToMinority | text | YES, NO | Only yes or no. The religion is not stored |
| stateId, districtId, talukaId, localityId | number | ids from the locations API | Unchanged |
| education.educationLevel | text | CLASS_1_TO_7, CLASS_8, CLASS_9_TO_10, CLASS_11_TO_12, DIPLOMA_ITI, GRADUATE, POST_GRADUATE, DOCTORATE | Was free text |
| education.course | text | free text, up to 100 characters | Unchanged |
| occupation.occupation | text | FARMER, FARM_LABOURER, UNORGANISED_WORKER, ARTISAN, STREET_VENDOR, FISHERMAN, SELF_EMPLOYED, SALARIED, HOMEMAKER, UNEMPLOYED, RETIRED, OTHER | Was free text |
| occupation.landHoldingAcres | number | 0 or more | Unchanged |
| income.annualIncome | number | 0 or more | Family income per year. Unchanged |
| family.familySize | whole number | 1 to 50 | Unchanged |

Response: the same fields, plus `age` (a whole number, computed from `dateOfBirth`).

## Field names allowed in eligibility rules

`userType`, `age`, `gender`, `category`, `maritalStatus`, `residenceArea`, `rationCardType`, `disabilityPercentage`, `belongsToMinority`, `stateId`, `districtId`, `talukaId`, `localityId`, `educationLevel`, `course`, `occupation`, `landHoldingAcres`, `annualIncome`, `familySize`

Operators are unchanged: `>=`, `<=`, `=`, `IN`. The existing field names keep their meaning, so existing rules stay valid.

## Conditions we cannot check automatically

Some scheme conditions have no profile field (for example "Aadhaar-linked bank account", "CAP admission", "PM-KISAN beneficiary"). Each scheme keeps these as a list of **manual conditions**. The app shows them as "Please also check", and never treats them as met.

## Open points

- Dev 3: the AI request currently sends the whole profile. Decide whether the sensitive fields really help the ranking. If not, they are left out of the AI request.
- Marathi names and descriptions of schemes are planned for later.
- Users must be 18 or older. A parent or guardian applies on behalf of a child.