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

-- select * from jobs
-- select * from users
-- select * from items


-- insert roles
INSERT INTO roles (name) VALUES ('ROLE_MANAGER');
INSERT INTO roles (name) VALUES ('ROLE_TECHNICIAN');
INSERT INTO roles (name) VALUES ('ROLE_HEAD_STAFF');
INSERT INTO roles (name) VALUES ('ROLE_NORMAL_STAFF');

INSERT INTO departments (departmentid, depratment_name) VALUES ('1', 'Sukaputi');

--

-- get the role for specific user
SELECT roles.name AS role
FROM user_roles
         JOIN roles ON user_roles.role_id = roles.id
WHERE user_roles.user_id = 1;

-- get notes by userid













-- DItheM Queries
INSERT INTO item_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
                                                                                                 (1, 'Electronic', false, NOW(), 'system', NOW(), 'system'),
                                                                                                 (2, 'Computer', false, NOW(), 'system', NOW(), 'system');

INSERT INTO item_sub_type (id, type, item_type_id, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
                                                                                                                   (1, 'Printer', 1, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (2, 'Oscilloscope', 1, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (3, 'Computer', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (4, 'Laptop', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (5, 'RAM', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (6, 'Monitor', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (7, 'Keyboard', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (8, 'Mouse', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (9, 'Motherboard', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (10, 'Graphics Card', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (11, 'Power Supply', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (12, 'SSD', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (13, 'HDD', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (14, 'Cooling Fan', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (15, 'Optical Drive', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (16, 'CPU', 2, false, NOW(), 'system', NOW(), 'system'),
                                                                                                                   (17, 'Network Card', 2, false, NOW(), 'system', NOW(), 'system');

INSERT INTO invoice_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
                                                                                                    (1, 'Inventory', false, NOW(), 'system', NOW(), 'system'),
                                                                                                    (2, 'Non-Inventory', false, NOW(), 'system', NOW(), 'system');

INSERT INTO role_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
                                                                                                 (1, 'Technician', false, NOW(), 'system', NOW(), 'system'),
                                                                                                 (2, 'Manager', false, NOW(), 'system', NOW(), 'system'),
                                                                                                 (3, 'Staff', false, NOW(), 'system', NOW(), 'system'),
                                                                                                 (4, 'Department Head', false, NOW(), 'system', NOW(), 'system');

INSERT INTO spec_component_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
                                                                                                           (1, 'Brand', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (2, 'Model', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (3, 'CPU Gen', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (4, 'CPU Type', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (5, 'HDD Storage', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (6, 'SSD Storage', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (7, 'SSD Type', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (8, 'RAM Type', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (9, 'RAM Bus Speed', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (10, 'RAM Size', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (11, 'GPU Memory Size', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (12, 'Operating System', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (13, 'Screen Size', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (14, 'Battery Capacity', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (15, 'Power Supply Wattage', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (16, 'Motherboard Chipset', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (17, 'Network Card Type', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (18, 'USB Ports', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (19, 'Resolution', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (20, 'Speed', false, NOW(), 'system', NOW(), 'system'),
                                                                                                           (21, 'Color', false, NOW(), 'system', NOW(), 'system');


INSERT INTO spec_template (item_sub_type_id, spec_component_type_id) VALUES
-- Computer SubTypes (ID 3-17) with SpecComponentTypes (IDs 1-21)
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5),
(3, 6), (3, 7), (3, 8), (3, 9), (3, 10),
(3, 11), (3, 12), (3, 13), (3, 14), (3, 15),
(3, 16), (3, 17), (3, 18), (3, 19), (3, 20), (3, 21),
(4, 1), (4, 2), (4, 3), (4, 4), (4, 5),
(4, 6), (4, 7), (4, 8), (4, 9), (4, 10),
-- Repeat for other `ItemSubType` IDs
(5, 1), (5, 2), (5, 3), (5, 4), (5, 5),
(6, 1), (6, 2), (6, 3), (6, 4), (6, 5),
(7, 1), (7, 2), (7, 3), (7, 4), (7, 5);

