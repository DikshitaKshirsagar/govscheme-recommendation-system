CREATE TABLE profiles (
                          id          BIGINT      NOT NULL AUTO_INCREMENT PRIMARY KEY,
                          user_id     BIGINT      NOT NULL,
                          user_type   VARCHAR(20) NOT NULL,
                          age         INT,
                          category    VARCHAR(30),
                          state_id    BIGINT,
                          district_id BIGINT,
                          taluka_id   BIGINT,
                          locality_id BIGINT,
                          CONSTRAINT uk_profiles_user UNIQUE (user_id),
                          CONSTRAINT fk_profiles_user FOREIGN KEY (user_id) REFERENCES users (id)
);

CREATE TABLE education_details (
                                   id              BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                   profile_id      BIGINT NOT NULL,
                                   education_level VARCHAR(50),
                                   course          VARCHAR(100),
                                   CONSTRAINT uk_education_profile UNIQUE (profile_id),
                                   CONSTRAINT fk_education_profile FOREIGN KEY (profile_id) REFERENCES profiles (id)
);

CREATE TABLE occupation_details (
                                    id                 BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                    profile_id         BIGINT NOT NULL,
                                    occupation         VARCHAR(100),
                                    land_holding_acres DECIMAL(10, 2),
                                    CONSTRAINT uk_occupation_profile UNIQUE (profile_id),
                                    CONSTRAINT fk_occupation_profile FOREIGN KEY (profile_id) REFERENCES profiles (id)
);

CREATE TABLE income_details (
                                id            BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                profile_id    BIGINT NOT NULL,
                                annual_income DECIMAL(14, 2),
                                CONSTRAINT uk_income_profile UNIQUE (profile_id),
                                CONSTRAINT fk_income_profile FOREIGN KEY (profile_id) REFERENCES profiles (id)
);

CREATE TABLE family_details (
                                id          BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                                profile_id  BIGINT NOT NULL,
                                family_size INT,
                                CONSTRAINT uk_family_profile UNIQUE (profile_id),
                                CONSTRAINT fk_family_profile FOREIGN KEY (profile_id) REFERENCES profiles (id)
);