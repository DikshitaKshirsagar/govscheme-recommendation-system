CREATE TABLE schemes (
                         id                   BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
                         name                 VARCHAR(200)  NOT NULL,
                         description          VARCHAR(4000) NOT NULL,
                         category             VARCHAR(50)   NOT NULL,
                         status               VARCHAR(30)   NOT NULL,
                         source               VARCHAR(255),
                         last_verified_date   DATE,
                         official_link        VARCHAR(500),
                         application_deadline DATE
);

CREATE INDEX idx_schemes_status ON schemes (status);

CREATE TABLE scheme_benefits (
                                 id          BIGINT        NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                 scheme_id   BIGINT        NOT NULL,
                                 description VARCHAR(1000) NOT NULL,
                                 CONSTRAINT fk_scheme_benefits_scheme FOREIGN KEY (scheme_id) REFERENCES schemes (id)
);

CREATE TABLE scheme_documents (
                                  id        BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                  scheme_id BIGINT       NOT NULL,
                                  name      VARCHAR(255) NOT NULL,
                                  CONSTRAINT fk_scheme_documents_scheme FOREIGN KEY (scheme_id) REFERENCES schemes (id)
);

CREATE TABLE scheme_locations (
                                  id          BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                  scheme_id   BIGINT NOT NULL,
                                  state_id    BIGINT NOT NULL,
                                  district_id BIGINT,
                                  CONSTRAINT fk_scheme_locations_scheme FOREIGN KEY (scheme_id) REFERENCES schemes (id),
                                  CONSTRAINT fk_scheme_locations_state FOREIGN KEY (state_id) REFERENCES states (id),
                                  CONSTRAINT fk_scheme_locations_district FOREIGN KEY (district_id) REFERENCES districts (id)
);

CREATE TABLE scheme_eligibility_rules (
                                          id            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                          scheme_id     BIGINT       NOT NULL,
                                          field         VARCHAR(50)  NOT NULL,
                                          operator      VARCHAR(5)   NOT NULL,
                                          rule_value    VARCHAR(255) NOT NULL,
                                          logical_group INT          NOT NULL,
                                          CONSTRAINT fk_scheme_rules_scheme FOREIGN KEY (scheme_id) REFERENCES schemes (id)
);