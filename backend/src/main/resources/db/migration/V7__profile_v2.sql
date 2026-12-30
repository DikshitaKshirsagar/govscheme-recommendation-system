-- V7: profile v2 (see docs/profile-fields-v2.md)
-- All new columns are optional. Age is no longer stored: it is computed from date_of_birth.
-- Profiles saved before this migration lose their age and must be saved again (development data only).

ALTER TABLE profiles ADD COLUMN date_of_birth DATE;
ALTER TABLE profiles ADD COLUMN gender VARCHAR(10);
ALTER TABLE profiles ADD COLUMN marital_status VARCHAR(30);
ALTER TABLE profiles ADD COLUMN residence_area VARCHAR(10);
ALTER TABLE profiles ADD COLUMN ration_card_type VARCHAR(15);
ALTER TABLE profiles ADD COLUMN disability_percentage INT;
ALTER TABLE profiles ADD COLUMN belongs_to_minority VARCHAR(3);
ALTER TABLE profiles DROP COLUMN age;