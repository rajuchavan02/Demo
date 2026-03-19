CREATE TABLE pin_code (
    id BIGSERIAL PRIMARY KEY,
    pin_code VARCHAR(6),
    city_id BIGINT
--    state_id BIGINT
);


ALTER TABLE pin_code ADD CONSTRAINT fk_pincode_city FOREIGN KEY (city_id) REFERENCES city(id)
ON DELETE SET NULL;
--
--ALTER TABLE pin_code ADD CONSTRAINT fk_pincode_state FOREIGN KEY (state_id) REFERENCES state(id)
--ON DELETE SET NULL;
