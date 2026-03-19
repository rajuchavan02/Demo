INSERT INTO state(state_name)
VALUES
('MUMBAI'),
('PUNE'),
('GOA'),
('GUJARAT')
ON CONFLICT(id)
DO UPDATE SET
state_name = EXCLUDED.state_name;