ALTER TABLE student
ADD CONSTRAINT uk_student_email UNIQUE (email);

ALTER TABLE student
ADD CONSTRAINT uk_student_phone UNIQUE (phone);
