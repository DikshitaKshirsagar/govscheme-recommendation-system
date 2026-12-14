CREATE TABLE states (
                        id   BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        CONSTRAINT uk_states_name UNIQUE (name)
);

CREATE TABLE districts (
                           id       BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                           name     VARCHAR(100) NOT NULL,
                           state_id BIGINT       NOT NULL,
                           CONSTRAINT uk_districts_state_name UNIQUE (state_id, name),
                           CONSTRAINT fk_districts_state FOREIGN KEY (state_id) REFERENCES states (id)
);

CREATE TABLE talukas (
                         id          BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                         name        VARCHAR(100) NOT NULL,
                         district_id BIGINT       NOT NULL,
                         CONSTRAINT uk_talukas_district_name UNIQUE (district_id, name),
                         CONSTRAINT fk_talukas_district FOREIGN KEY (district_id) REFERENCES districts (id)
);

CREATE TABLE localities (
                            id        BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
                            name      VARCHAR(100) NOT NULL,
                            taluka_id BIGINT       NOT NULL,
                            CONSTRAINT uk_localities_taluka_name UNIQUE (taluka_id, name),
                            CONSTRAINT fk_localities_taluka FOREIGN KEY (taluka_id) REFERENCES talukas (id)
);