INSERT INTO student (name, email, phone)
VALUES
('Amit Kumar', 'amit@gmail.com', '9000000000'),
('Priya Singh', 'priya@gmail.com', '9619377228'),
('Rohit Rathod','rohit@gmail.com','9658741235'),
('Sachin Rathod','sachin@gmail.com','9658741234')

ON CONFLICT (email)
DO UPDATE SET
name = EXCLUDED.name,
phone = EXCLUDED.phone;

