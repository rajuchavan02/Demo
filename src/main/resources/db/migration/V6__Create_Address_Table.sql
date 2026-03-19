CREATE TABLE address (
    id BIGSERIAL PRIMARY KEY,
    pin_code_id BIGINT,
--    city_id BIGINT,
--    state_id BIGINT,
    student_id BIGINT
);

ALTER TABLE address ADD CONSTRAINT fk_address_pincode FOREIGN KEY (pin_code_id) REFERENCES pin_code(id)
ON DELETE SET NULL;

--ALTER TABLE address ADD CONSTRAINT fk_address_city FOREIGN KEY (city_id) REFERENCES city(id)
--ON DELETE SET NULL;
--
--ALTER TABLE address ADD CONSTRAINT fk_address_state FOREIGN KEY (state_id) REFERENCES state(id)
--ON DELETE SET NULL;
--
--ALTER TABLE address ADD CONSTRAINT fk_address_student FOREIGN KEY (student_id) REFERENCES student(student_id)
--ON DELETE SET NULL;
