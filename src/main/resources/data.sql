INSERT INTO users (user_name, email, phone_number,extension_number, full_name)
VALUES ('Kauhsika', 'kaushika.abc@example.com', '078555', '455', 'Kauhsika Weerakoon'),
       ('janedoe', 'jane.doe@example.com', '0987654321', '555', 'Jane Doe');


-- Insert dummy data into the items table
INSERT INTO items (serial_no)
VALUES ('SN12345'),
       ('SN67890');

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

-- Insert department data
INSERT INTO departments (depratment_name) VALUES ('IT');
INSERT INTO departments (depratment_name) VALUES ('Engineering');
INSERT INTO departments (depratment_name) VALUES ('Science');
INSERT INTO departments (depratment_name) VALUES ('Management');


-- insert job roles
INSERT INTO status (status) VALUES
                                ('pending'),
                                ('approved'),
                                ('returned'),
                                ('to_do'),
                                ('waiting'),
                                ('working'),
                                ('done'),
                                ('closed');











-- DItheM Queries
INSERT INTO supplier (supplier_name, supplier_address, contact_number, email_address, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES
    ('Tech Supplies Co.', '123 Technology Drive, Silicon Valley, CA', '123-456-7890', 'info@techsupplies.com', false, NOW(), 'system', NOW(), 'system'),
    ('Hardware Hub', '456 Industrial Way, Austin, TX', '987-654-3210', 'contact@hardwarehub.com', false, NOW(), 'system', NOW(), 'system'),
    ('Office Essentials Inc.', '789 Business Blvd, New York, NY', '555-123-4567', 'sales@officeessentials.com', false, NOW(), 'system', NOW(), 'system'),
    ('Global Distributors', '1010 Global Rd, Miami, FL', '800-987-6543', 'support@globaldistributors.com', false, NOW(), 'system', NOW(), 'system'),
    ('Fast Track Supplies', '202 Quick Lane, Seattle, WA', '999-888-7776', 'service@fasttracksupplies.com', false, NOW(), 'system', NOW(), 'system');

INSERT INTO item_type (type, is_deleted, created_on, created_by, updated_on, updated_by)
VALUES  ('Electronic', false, NOW(), 'system', NOW(), 'system'),
        ('Computer', false, NOW(), 'system', NOW(), 'system');

INSERT INTO item_sub_type (type, naming_logic, item_type_id, is_deleted, created_on, created_by, updated_on, updated_by) VALUES
       ('Printer', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       ('Oscilloscope', '[1,2]', 1, false, NOW(), 'system', NOW(), 'system'),
       ('Computer', '[1,2,4,3,5,6,7,10,8,11]', 2, false, NOW(), 'system', NOW(), 'system'),
       ('Laptop', '[1,2,4,3,5,6,7,10,8,11]', 2, false, NOW(), 'system', NOW(), 'system'),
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
       ('GPU', null, false, NOW(), 'system', NOW(), 'system'),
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

insert into sub_category_type (is_deleted, created_on, deleted_on, spec_component_type_id, updated_on, created_by, deleted_by, updated_by, type)
values  (false, '2024-12-18 14:09:18.816978', null, 1, '2024-12-18 14:09:18.816978', 'system', null, 'system', 'Samsung'),
        (false, '2024-12-18 14:09:18.816978', null, 1, '2024-12-18 14:09:18.816978', 'system', null, 'system', 'Dell'),
        (false, null, null, 2, null, 'system', null, 'system', 'Inspiron 3520'),
        (false, null, null, 3, null, 'system', null, 'system', '12 Gen'),
        (false, null, null, 4, null, 'system', null, 'system', 'i5'),
        (false, null, null, 6, null, 'system', null, 'system', '512GB'),
        (false, null, null, 7, null, 'system', null, 'system', 'M.2 NVMe'),
        (false, null, null, 8, null, 'system', null, 'system', 'DDR4'),
        (false, null, null, 10, null, 'system', null, 'system', '8GB'),
        (false, null, null, 11, null, 'system', null, 'system', 'Intel UHD Graphics'),
        (false, null, null, 12, null, 'system', null, 'system', 'Windows 11 Home'),
        (false, null, null, 13, null, 'system', null, 'system', '1920×1080'),
        (false, null, null, 14, null, 'system', null, 'system', '41 Wh'),
        (false, null, null, 15, null, 'system', null, 'system', '65W AC'),
        (false, null, null, 1, null, 'system', null, 'system', 'Apple'),
        (false, null, null, 3, null, 'system', null, 'system', '5 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '6 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '7 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '8 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '10 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '11 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '13 Gen'),
        (false, null, null, 3, null, 'system', null, 'system', '14 Gen'),
        (false, null, null, 4, null, 'system', null, 'system', 'i3'),
        (false, null, null, 4, null, 'system', null, 'system', 'i7'),
        (false, null, null, 4, null, 'system', null, 'system', 'i9'),
        (false, null, null, 5, null, 'system', null, 'system', '1TB'),
        (false, null, null, 5, null, 'system', null, 'system', '2TB'),
        (false, null, null, 6, null, 'system', null, 'system', '256GB'),
        (false, null, null, 6, null, 'system', null, 'system', '1TB'),
        (false, null, null, 7, null, 'system', null, 'system', 'SATA'),
        (false, null, null, 8, null, 'system', null, 'system', 'DDR5'),
        (false, null, null, 10, null, 'system', null, 'system', '4GB'),
        (false, null, null, 10, null, 'system', null, 'system', '16GB'),
        (false, null, null, 10, null, 'system', null, 'system', '32GB'),
        (false, null, null, 12, null, 'system', null, 'system', 'Windows 10 Home'),
        (false, null, null, 2, null, 'system', null, 'system', 'Vostro 3520'),
        (false, null, null, 7, null, 'system', null, 'system', '4.0 NVMe'),
        (false, null, null, 1, null, 'system', null, 'system', 'Adata'),
        (false, null, null, 9, null, 'system', null, 'system', '3200Mhz'),
        (false, null, null, 1, null, 'system', null, 'system', 'Corsair'),
        (false, null, null, 2, null, 'system', null, 'system', 'Thinkpad'),
        (false, null, null, 2, null, 'system', null, 'system', 'Vengence RGB RS'),
        (false, null, null, 9, null, 'system', null, 'system', '3600MHz'),
        (false, null, null, 1, null, 'system', null, 'system', 'Fantech'),
        (false, null, null, 2, null, 'system', null, 'system', 'Rhasta II G13 Pro Gaming Mouse');

insert into specification (is_deleted, is_serial_number_available, created_on, deleted_on, item_sub_type_id, updated_on, created_by, deleted_by, updated_by, item_name, specification)
values  (false, true, null, null, 3, null, 'system', null, 'system', 'Dell Inspiron 3520 i5 12 Gen 512GB SDD M.2 NVMe 8GB DDR4 Intel UHD Graphics', '[{"key":1,"value":2},{"key":2,"value":3},{"key":3,"value":4},{"key":4,"value":5},{"key":5,"value":null},{"key":6,"value":6},{"key":7,"value":7},{"key":8,"value":8},{"key":9,"value":null},{"key":10,"value":9},{"key":11,"value":10},{"key":12,"value":11},{"key":13,"value":12},{"key":14,"value":13},{"key":15,"value":14},{"key":16,"value":null},{"key":17,"value":null},{"key":18,"value":null}]'),
        (false, true, null, null, 3, null, 'system', null, 'system', 'Dell Vostro 3520 i7 12 Gen 512GB SDD 4.0 NVMe 8GB DDR4 Intel UHD Graphics', '[{"key":1,"value":2},{"key":2,"value":37},{"key":3,"value":4},{"key":4,"value":25},{"key":5,"value":null},{"key":6,"value":6},{"key":7,"value":38},{"key":8,"value":8},{"key":9,"value":null},{"key":10,"value":9},{"key":11,"value":10},{"key":12,"value":11},{"key":13,"value":12},{"key":14,"value":13},{"key":15,"value":14},{"key":16,"value":null},{"key":17,"value":null},{"key":18,"value":null}]'),
        (false, true, null, null, 5, null, 'system', null, 'system', 'Adata 16GB DDR4 3200MHz', '[{"key":1,"value":39},{"key":8,"value":8},{"key":9,"value":40},{"key":10,"value":34}]'),
        (false, true, null, null, 5, null, 'system', null, 'system', 'Corsair Vengence RGB RS 8GB DDR4 3600MHz', '[{"key":1,"value":41},{"key":2,"value":43},{"key":10,"value":9},{"key":9,"value":44},{"key":8,"value":8}]'),
        (false, false, null, null, 8, null, 'system', null, 'system', 'Fantech Rhasta II G13 Pro Gaming Mouse', '[{"key":1,"value":45},{"key":2,"value":46}]');

insert into invoice (invoice_date, is_deleted, created_on, deleted_on, invoice_type, supplier_id, updated_on, created_by, deleted_by, updated_by, invoice_number, purchase_order_no)
values
    ('2024-12-18', false, null, null, 1, 2, null, null, null, null, 'INV-1', '132'),
    ('2024-12-18', false, null, null, 2, 1, null, null, null, null, 'INV-2', '143');


insert into invoiceitem (is_deleted, quantity, unitprice, warrentyperiod, created_on, deleted_on, invoice_id, specification_id, updated_on, created_by, deleted_by, updated_by)
values  (false, 5, 2500, 0, null, null, 1, 5, null, 'system', null, 'system'),
        (false, 5, 16000, 6, null, null, 1, 4, null, 'system', null, 'system'),
        (false, 5, 360000, 12, null, null, 2, 1, null, 'system', null, 'system');

insert into items (invoice_item_id, specification_id, serial_no, status, is_deleted, updated_on, created_by, deleted_by, updated_by)
values  (2,  4,'ABX23-94JQ7-001', false, false, null, 'system', null, 'system'),
        (2, 4, 'ZX78-QW12L-AX90', false, false, null, 'system', null, 'system'),
        (2, 4, 'HJ45-PT98V-YZ56', false, false, null, 'system', null, 'system'),
        (2, 4, 'R2D2-C3P0-22G9', false, false, null, 'system', null, 'system'),
        (2, 4, 'PLNK-8472-KW12', false, false, null, 'system', null, 'system'),
        (3, 1, 'XYNW-1458-ZQB3', false, false, null, 'system', null, 'system'),
        (3, 1, 'TRG92-LX45-MN78', false, false, null, 'system', null, 'system'),
        (3, 1, 'VT45-YK32-RW89', false, false, null, 'system', null, 'system'),
        (3, 1, 'DLX22-3RWP-QA56', false, false, null, 'system', null, 'system'),
        (3, 1, 'KM45-89LT-ZX34', false, false, null, 'system', null, 'system');