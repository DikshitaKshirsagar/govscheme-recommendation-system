# ER diagram

Built from the Flyway migrations V2 to V5 (`backend/src/main/resources/db/migration`).
The migration files are the source of truth. If a table changes, update this file in the same pull request.

```mermaid
erDiagram
    users ||--o| profiles : "has one"
    profiles ||--o| education_details : "has"
    profiles ||--o| occupation_details : "has"
    profiles ||--o| income_details : "has"
    profiles ||--o| family_details : "has"

    states ||--o{ districts : "contains"
    districts ||--o{ talukas : "contains"
    talukas ||--o{ localities : "contains"

    schemes ||--o{ scheme_benefits : "offers"
    schemes ||--o{ scheme_documents : "requires"
    schemes ||--o{ scheme_locations : "limited to"
    schemes ||--o{ scheme_eligibility_rules : "decided by"
    states ||--o{ scheme_locations : "state"
    districts |o--o{ scheme_locations : "district (optional)"

    users {
        bigint id PK
        varchar name
        varchar email UK
        varchar password_hash
        varchar role "USER or ADMIN"
        datetime created_at
    }
    profiles {
        bigint id PK
        bigint user_id FK, UK
        varchar user_type "STUDENT, FARMER or OTHER"
        int age
        varchar category
        bigint state_id
        bigint district_id
        bigint taluka_id
        bigint locality_id
    }
    education_details {
        bigint id PK
        bigint profile_id FK, UK
        varchar education_level
        varchar course
    }
    occupation_details {
        bigint id PK
        bigint profile_id FK, UK
        varchar occupation
        decimal land_holding_acres
    }
    income_details {
        bigint id PK
        bigint profile_id FK, UK
        decimal annual_income
    }
    family_details {
        bigint id PK
        bigint profile_id FK, UK
        int family_size
    }
    states {
        bigint id PK
        varchar name UK
    }
    districts {
        bigint id PK
        varchar name
        bigint state_id FK
    }
    talukas {
        bigint id PK
        varchar name
        bigint district_id FK
    }
    localities {
        bigint id PK
        varchar name
        bigint taluka_id FK
    }
    schemes {
        bigint id PK
        varchar name
        varchar description
        varchar category
        varchar status "DRAFT, PENDING_VERIFICATION, ACTIVE, EXPIRING_SOON, EXPIRED, ARCHIVED"
        varchar source
        date last_verified_date
        varchar official_link
        date application_deadline
    }
    scheme_benefits {
        bigint id PK
        bigint scheme_id FK
        varchar description
    }
    scheme_documents {
        bigint id PK
        bigint scheme_id FK
        varchar name
    }
    scheme_locations {
        bigint id PK
        bigint scheme_id FK
        bigint state_id FK
        bigint district_id FK "empty means the whole state"
    }
    scheme_eligibility_rules {
        bigint id PK
        bigint scheme_id FK
        varchar field
        varchar operator "operator is one of >=, <=, = or IN"
        varchar rule_value
        int logical_group "AND inside a group, OR between groups"
    }
```

## Naming and design notes

- Table names are plural, column names use snake_case.
- Each one-to-one table (`profiles` and the four `*_details` tables) has a unique foreign key.
- `profiles.state_id`, `district_id`, `taluka_id` and `locality_id` point to the location tables, but they are **not** database foreign keys. They are checked by the application.
- A scheme with no rows in `scheme_locations` is available everywhere.
- Every table change is a **new** migration file. Never edit an existing `V` file.

## Not built yet (planned for later weeks)

`applications`, `notifications` and `audit_logs` are added by the backend in Weeks 8 to 10.