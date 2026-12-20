# GovScheme ER Diagram (DRAFT - to be agreed with Dev 1)

```mermaid
erDiagram
    users ||--o| profiles : has
    profiles ||--o| education_details : has
    profiles ||--o| occupation_details : has
    profiles ||--o| income_details : has
    profiles ||--o| family_details : has

    states ||--o{ districts : contains
    districts ||--o{ talukas : contains
    talukas ||--o{ localities : contains

    schemes ||--o{ scheme_benefits : has
    schemes ||--o{ scheme_documents : requires
    schemes ||--o{ scheme_locations : "restricted to"
    schemes ||--o{ scheme_eligibility_rules : "evaluated by"

    users ||--o{ applications : tracks
    schemes ||--o{ applications : "applied for"
    users ||--o{ notifications : receives
    users ||--o{ audit_logs : "admin_user_id"

    users { bigint id PK
            varchar email UK
            varchar role }
    schemes { bigint id PK
              varchar name
              varchar status
              date last_verified_date }
    scheme_eligibility_rules { bigint id PK
                               bigint scheme_id FK
                               varchar field
                               varchar operator
                               varchar value
                               varchar logical_group }
    applications { bigint id PK
                   bigint user_id FK
                   bigint scheme_id FK
                   varchar status }
    audit_logs { bigint id PK
                 bigint admin_user_id FK
                 varchar entity_type
                 varchar action }
```

Conventions: snake_case columns, plural table names, every foreign key indexed,
every schema change is a new Flyway file V{n}__description.sql (never edited).