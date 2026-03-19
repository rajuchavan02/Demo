CREATE TABLE city (
    id BIGSERIAL PRIMARY KEY,
    city_name VARCHAR(255) NOT NULL,
    state_id BIGINT
);


ALTER TABLE city ADD CONSTRAINT fk_city_state FOREIGN KEY (state_id) REFERENCES state(id)
ON DELETE SET NULL;
