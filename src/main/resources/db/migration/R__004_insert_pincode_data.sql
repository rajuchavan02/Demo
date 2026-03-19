INSERT INTO pin_code
(pin_code,city_id)
VALUES
('400007',2),
('400001',1),
('400005',3),
('400003',2)
ON CONFLICT (pin_code)
DO UPDATE SET
city_id = EXCLUDED.city_id;