INSERT INTO users (user_name, email, phone_number,extension_number, full_name)
VALUES ('Kauhsika', 'kaushika.abc@example.com', '078555', '455', 'Kauhsika Weerakoon'),
       ('janedoe', 'jane.doe@example.com', '0987654321', '555', 'Jane Doe');


-- Insert dummy data into the items table
INSERT INTO items (item_name, serial_no)
VALUES ('Laptop', 'SN12345'),
       ('Printer', 'SN67890');

-- Insert dummy data into the jobs table
INSERT INTO jobs (job_no, fault_description, approved_date, submitted_date, created_person_id, item_serial_no)
VALUES (1001, 'Laptop not booting up', '2024-10-01 10:00:00', '2024-10-01 09:00:00', 1, 'SN12345'),
       (1002, 'Printer jammed', '2024-10-02 12:00:00', '2024-10-02 11:30:00', 2, 'SN67890');

select * from jobs
select * from users
select * from items


-- insert roles
INSERT INTO roles (name) VALUES ('ROLE_MANAGER');
INSERT INTO roles (name) VALUES ('ROLE_TECHNICIAN');
INSERT INTO roles (name) VALUES ('ROLE_HEAD_STAFF');
INSERT INTO roles (name) VALUES ('ROLE_NORMAL_STAFF');

--

-- get the role for specific user
SELECT roles.name AS role
FROM user_roles
         JOIN roles ON user_roles.role_id = roles.id
WHERE user_roles.user_id = 1;

-- get notes by userid

