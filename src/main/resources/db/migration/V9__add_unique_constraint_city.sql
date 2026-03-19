ALTER TABLE city
ADD CONSTRAINT uk_city_name_state UNIQUE (city_name,state_id);