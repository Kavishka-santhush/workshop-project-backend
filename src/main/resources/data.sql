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
INSERT INTO item_type (type, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES  ('Electronic', false, NOW(), 'system', NOW(), 'system'),
        ('Computer', false, NOW(), 'system', NOW(), 'system');

INSERT INTO item_sub_type (type, naming_logic, item_type_id, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
       ('Printer', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       ('Oscilloscope', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       ('Computer', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Laptop', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('RAM', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Monitor', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Keyboard', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Mouse', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Motherboard', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Graphics Card', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Power Supply', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('SSD', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('HDD', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Cooling Fan', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Optical Drive', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('CPU', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Network Card', '[1,2,3,4,5]', 2, false, NOW(), 'system', NOW(), 'system');

INSERT INTO invoice_type (type, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
    ('Inventory', false, NOW(), 'system', NOW(), 'system'),
    ('Non-Inventory', false, NOW(), 'system', NOW(), 'system');

INSERT INTO spec_component_type (type, naming_postfix, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES ('Brand', null, false, NOW(), 'system', NOW(), 'system'),
       ('Model', null, false, NOW(), 'system', NOW(), 'system'),
       ('CPU Gen', null, false, NOW(), 'system', NOW(), 'system'),
       ('CPU Type', null, false, NOW(), 'system', NOW(), 'system'),
       ('HDD Storage', 'HDD', false, NOW(), 'system', NOW(), 'system'),
       ('SSD Storage', 'SDD', false, NOW(), 'system', NOW(), 'system'),
       ('SSD Type', null, false, NOW(), 'system', NOW(), 'system'),
       ('RAM Type', null, false, NOW(), 'system', NOW(), 'system'),
       ('RAM Bus Speed', null, false, NOW(), 'system', NOW(), 'system'),
       ('RAM Size', null, false, NOW(), 'system', NOW(), 'system'),
       ('GPU Memory Size', null, false, NOW(), 'system', NOW(), 'system'),
       ('Operating System', null, false, NOW(), 'system', NOW(), 'system'),
       ('Screen Size', null, false, NOW(), 'system', NOW(), 'system'),
       ('Battery Capacity', null, false, NOW(), 'system', NOW(), 'system'),
       ('Power Supply Wattage', null, false, NOW(), 'system', NOW(), 'system'),
       ('Motherboard Chipset', null, false, NOW(), 'system', NOW(), 'system'),
       ('Network Card Type', null, false, NOW(), 'system', NOW(), 'system'),
       ('USB Ports', null, false, NOW(), 'system', NOW(), 'system'),
       ('Resolution', null, false, NOW(), 'system', NOW(), 'system'),
       ('Speed', null, false, NOW(), 'system', NOW(), 'system'),
       ('Color', null, false, NOW(), 'system', NOW(), 'system');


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

INSERT INTO sub_category_type (type, spec_component_type_id, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    ('Samsung', 1, false, NOW(), 'system', NOW(), 'system'),
    ('Dell', 1, false, NOW(), 'system', NOW(), 'system');

INSERT INTO specification (item_name, is_serial_number_available, item_sub_type_id, specification, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    ('Dell XPS 15 9530 13th Gen Core i7-13700H 32GB RAM RTX 4070', true, 3, '[{"key":1,"value":1},{"key":2,"value":1}]', false, NOW(), 'system', NOW(), 'system'),
    ('MacBook Pro 16 (2023) Apple M2 Max 32GB RAM 38-core GPU', false, 3, '[{"key":1,"value":1},{"key":2,"value":1}]',false, NOW(), 'system', NOW(), 'system');

INSERT INTO supplier (supplier_name, supplier_address, contact_number, email_address, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    ('Tech Supplies Co.', '123 Technology Drive, Silicon Valley, CA', '123-456-7890', 'info@techsupplies.com', false, NOW(), 'system', NOW(), 'system'),
    ('Hardware Hub', '456 Industrial Way, Austin, TX', '987-654-3210', 'contact@hardwarehub.com', false, NOW(), 'system', NOW(), 'system'),
    ('Office Essentials Inc.', '789 Business Blvd, New York, NY', '555-123-4567', 'sales@officeessentials.com', false, NOW(), 'system', NOW(), 'system'),
    ('Global Distributors', '1010 Global Rd, Miami, FL', '800-987-6543', 'support@globaldistributors.com', false, NOW(), 'system', NOW(), 'system'),
    ('Fast Track Supplies', '202 Quick Lane, Seattle, WA', '999-888-7776', 'service@fasttracksupplies.com', false, NOW(), 'system', NOW(), 'system');
