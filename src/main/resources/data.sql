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

--

-- get the role for specific user
SELECT roles.name AS role
FROM user_roles
         JOIN roles ON user_roles.role_id = roles.id
WHERE user_roles.user_id = 1;

-- get notes by userid













-- DItheM Queries
INSERT INTO item_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES  (1, 'Electronic', false, NOW(), 'system', NOW(), 'system'),
        (2, 'Computer', false, NOW(), 'system', NOW(), 'system');

INSERT INTO item_sub_type (id, type, naming_logic, item_type_id, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
       (1, 'Printer', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       (2, 'Oscilloscope', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       (3, 'Computer', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (4, 'Laptop', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (5, 'RAM', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (6, 'Monitor', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (7, 'Keyboard', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (8, 'Mouse', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (9, 'Motherboard', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (10, 'Graphics Card', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (11, 'Power Supply', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (12, 'SSD', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (13, 'HDD', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (14, 'Cooling Fan', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (15, 'Optical Drive', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (16, 'CPU', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       (17, 'Network Card', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system');

INSERT INTO invoice_type (id, type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
    (1, 'Inventory', false, NOW(), 'system', NOW(), 'system'),
    (2, 'Non-Inventory', false, NOW(), 'system', NOW(), 'system');

INSERT INTO spec_component_type (id, type, naming_postfix, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES (1, 'Brand', null, false, NOW(), 'system', NOW(), 'system'),
       (2, 'Model', null, false, NOW(), 'system', NOW(), 'system'),
       (3, 'CPU Gen', null, false, NOW(), 'system', NOW(), 'system'),
       (4, 'CPU Type', null, false, NOW(), 'system', NOW(), 'system'),
       (5, 'HDD Storage', 'HDD', false, NOW(), 'system', NOW(), 'system'),
       (6, 'SSD Storage', 'SDD', false, NOW(), 'system', NOW(), 'system'),
       (7, 'SSD Type', null, false, NOW(), 'system', NOW(), 'system'),
       (8, 'RAM Type', null, false, NOW(), 'system', NOW(), 'system'),
       (9, 'RAM Bus Speed', null, false, NOW(), 'system', NOW(), 'system'),
       (10, 'RAM Size', null, false, NOW(), 'system', NOW(), 'system'),
       (11, 'GPU Memory Size', null, false, NOW(), 'system', NOW(), 'system'),
       (12, 'Operating System', null, false, NOW(), 'system', NOW(), 'system'),
       (13, 'Screen Size', null, false, NOW(), 'system', NOW(), 'system'),
       (14, 'Battery Capacity', null, false, NOW(), 'system', NOW(), 'system'),
       (15, 'Power Supply Wattage', null, false, NOW(), 'system', NOW(), 'system'),
       (16, 'Motherboard Chipset', null, false, NOW(), 'system', NOW(), 'system'),
       (17, 'Network Card Type', null, false, NOW(), 'system', NOW(), 'system'),
       (18, 'USB Ports', null, false, NOW(), 'system', NOW(), 'system'),
       (19, 'Resolution', null, false, NOW(), 'system', NOW(), 'system'),
       (20, 'Speed', null, false, NOW(), 'system', NOW(), 'system'),
       (21, 'Color', null, false, NOW(), 'system', NOW(), 'system');


INSERT INTO spec_template (item_sub_type_id, spec_component_type_id) VALUES
(3, 1), (3, 2), (3, 3), (3, 4), (3, 5),
(3, 6), (3, 7), (3, 8), (3, 9), (3, 10),
(3, 11), (3, 12), (3, 13), (3, 14), (3, 15),
(3, 16), (3, 17), (3, 18),

(4, 1), (4, 2), (4, 3), (4, 4), (4, 5),
(4, 6), (4, 7), (4, 8), (4, 9), (4, 10),

(5, 1), (5, 2), (5, 3), (5, 4), (5, 5),
(6, 1), (6, 2), (6, 3), (6, 4), (6, 5),
(7, 1), (7, 2), (7, 3), (7, 4), (7, 5);

INSERT INTO sub_category_type (id, type, spec_component_type_id, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    (1, 'Samsung', 1, false, NOW(), 'system', NOW(), 'system'),
    (2, 'Dell', 1, false, NOW(), 'system', NOW(), 'system');

INSERT INTO specification (specification_id, item_name, is_serial_number_available, item_sub_type_id, specification, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    (1, 'Dell XPS 15 9530 13th Gen Core i7-13700H 32GB RAM RTX 4070', true, 3, '[{"key":1,"value":1},{"key":2,"value":1}]', false, NOW(), 'system', NOW(), 'system'),
    (2, 'MacBook Pro 16 (2023) Apple M2 Max 32GB RAM 38-core GPU', false, 3, '[{"key":1,"value":1},{"key":2,"value":1}]',false, NOW(), 'system', NOW(), 'system');