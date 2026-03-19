INSERT INTO city
(city_name,state_id)
VALUES
('PUNE',1),
('PUNE',2),
('GOA', 4)
ON CONFLICT (city_name,state_id)
DO UPDATE SET
city_name = EXCLUDED.city_name;