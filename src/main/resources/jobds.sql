-- Generating 30 datasets for the jobs table with created_person_id and item_owner_id as 10

INSERT INTO jobs (
    current_status, approved_date, created_date, created_person_id, item_owner_id,
    job_due_date, job_no, submitted_date, technician_id, accessories, extension_no,
    fault_description, is_deleted, item_serial_no
)
VALUES
    (1, NOW(), NOW(), 10, 10, NOW() + INTERVAL '5 days', 1001, NOW(), NULL, 'Cable', 'EXT001', 'No display', 'false', 'ABX23-94JQ7-001'),
    (2, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1002, NOW(), NULL, 'Monitor', 'EXT002', 'Overheating', 'false', 'ZX78-QW12L-AX90'),
    (3, NOW(), NOW(), 10, 10, NOW() + INTERVAL '7 days', 1003, NOW(), NULL, 'Keyboard', 'EXT003', 'Sticky keys', 'false', 'HJ45-PT98V-YZ56'),
    (4, NOW(), NOW(), 10, 10, NOW() + INTERVAL '3 days', 1004, NOW(), NULL, 'Mouse', 'EXT004', 'Unresponsive', 'false', 'R2D2-C3P0-22G9'),
    (5, NOW(), NOW(), 10, 10, NOW() + INTERVAL '4 days', 1005, NOW(), NULL, 'SSD', 'EXT005', 'Slow read/write', 'false', 'PLNK-8472-KW12'),
    (6, NOW(), NOW(), 10, 10, NOW() + INTERVAL '8 days', 1006, NOW(), NULL, 'Graphics Card', 'EXT006', 'Screen artifacts', 'false', 'XYNW-1458-ZQB3'),
    (7, NOW(), NOW(), 10, 10, NOW() + INTERVAL '2 days', 1007, NOW(), NULL, 'CPU', 'EXT007', 'No boot', 'false', 'TRG92-LX45-MN78'),
    (8, NOW(), NOW(), 10, 10, NOW() + INTERVAL '5 days', 1008, NOW(), NULL, 'RAM', 'EXT008', 'Frequent crashes', 'false', 'VT45-YK32-RW89'),
    (1, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1009, NOW(), NULL, 'Power Supply', 'EXT009', 'No power', 'false', 'DLX22-3RWP-QA56'),
    (2, NOW(), NOW(), 10, 10, NOW() + INTERVAL '7 days', 1010, NOW(), NULL, 'Motherboard', 'EXT010', 'No display', 'false', 'KM45-89LT-ZX34'),
    (3, NOW(), NOW(), 10, 10, NOW() + INTERVAL '3 days', 1011, NOW(), NULL, 'Hard Drive', 'EXT011', 'Corrupted data', 'false', 'ABX23-94JQ7-001'),
    (4, NOW(), NOW(), 10, 10, NOW() + INTERVAL '9 days', 1012, NOW(), NULL, 'Network Card', 'EXT012', 'No internet connection', 'false', 'ZX78-QW12L-AX90'),
    (5, NOW(), NOW(), 10, 10, NOW() + INTERVAL '4 days', 1013, NOW(), NULL, 'Monitor', 'EXT013', 'Flickering screen', 'false', 'HJ45-PT98V-YZ56'),
    (6, NOW(), NOW(), 10, 10, NOW() + INTERVAL '8 days', 1014, NOW(), NULL, 'Keyboard', 'EXT014', 'Unresponsive keys', 'false', 'R2D2-C3P0-22G9'),
    (7, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1015, NOW(), NULL, 'RAM', 'EXT015', 'Memory errors', 'false', 'PLNK-8472-KW12'),
    (8, NOW(), NOW(), 10, 10, NOW() + INTERVAL '3 days', 1016, NOW(), NULL, 'CPU', 'EXT016', 'Overheating', 'false', 'XYNW-1458-ZQB3'),
    (1, NOW(), NOW(), 10, 10, NOW() + INTERVAL '7 days', 1017, NOW(), NULL, 'SSD', 'EXT017', 'Not detected', 'false', 'TRG92-LX45-MN78'),
    (2, NOW(), NOW(), 10, 10, NOW() + INTERVAL '4 days', 1018, NOW(), NULL, 'Graphics Card', 'EXT018', 'Driver issues', 'false', 'VT45-YK32-RW89'),
    (3, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1019, NOW(), NULL, 'Power Supply', 'EXT019', 'Voltage fluctuation', 'false', 'DLX22-3RWP-QA56'),
    (4, NOW(), NOW(), 10, 10, NOW() + INTERVAL '8 days', 1020, NOW(), NULL, 'Network Card', 'EXT020', 'Slow network', 'false', 'KM45-89LT-ZX34'),
    (5, NOW(), NOW(), 10, 10, NOW() + INTERVAL '3 days', 1021, NOW(), NULL, 'Hard Drive', 'EXT021', 'Not responding', 'false', 'ABX23-94JQ7-001'),
    (6, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1022, NOW(), NULL, 'Motherboard', 'EXT022', 'No power', 'false', 'ZX78-QW12L-AX90'),
    (7, NOW(), NOW(), 10, 10, NOW() + INTERVAL '5 days', 1023, NOW(), NULL, 'Monitor', 'EXT023', 'Dim screen', 'false', 'HJ45-PT98V-YZ56'),
    (8, NOW(), NOW(), 10, 10, NOW() + INTERVAL '9 days', 1024, NOW(), NULL, 'Keyboard', 'EXT024', 'Broken keys', 'false', 'R2D2-C3P0-22G9'),
    (1, NOW(), NOW(), 10, 10, NOW() + INTERVAL '2 days', 1025, NOW(), NULL, 'Power Supply', 'EXT025', 'Intermittent power', 'false', 'PLNK-8472-KW12'),
    (2, NOW(), NOW(), 10, 10, NOW() + INTERVAL '6 days', 1026, NOW(), NULL, 'SSD', 'EXT026', 'Corruption errors', 'false', 'XYNW-1458-ZQB3'),
    (3, NOW(), NOW(), 10, 10, NOW() + INTERVAL '7 days', 1027, NOW(), NULL, 'RAM', 'EXT027', 'Blue screen of death', 'false', 'TRG92-LX45-MN78'),
    (4, NOW(), NOW(), 10, 10, NOW() + INTERVAL '8 days', 1028, NOW(), NULL, 'Motherboard', 'EXT028', 'Fried components', 'false', 'VT45-YK32-RW89'),
    (5, NOW(), NOW(), 10, 10, NOW() + INTERVAL '3 days', 1029, NOW(), NULL, 'Graphics Card', 'EXT029', 'No signal', 'false', 'DLX22-3RWP-QA56'),
    (6, NOW(), NOW(), 10, 10, NOW() + INTERVAL '4 days', 1030, NOW(), NULL, 'Network Card', 'EXT030', 'Disconnected', 'false', 'KM45-89LT-ZX34');


