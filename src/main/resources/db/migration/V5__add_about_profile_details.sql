ALTER TABLE profiles
    ADD COLUMN education_qualification VARCHAR(180),
    ADD COLUMN education_institution VARCHAR(180),
    ADD COLUMN education_year VARCHAR(60),
    ADD COLUMN current_focus VARCHAR(1000),
    ADD COLUMN interests TEXT;
