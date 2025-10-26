-- V15: Insert sample addons
INSERT INTO addon (id, name, description, price, active, created_at, updated_at) VALUES
(UUID_TO_BIN('11111111-1111-1111-1111-111111111111'), 'Airport Transfer', 'Complimentary airport pickup and drop-off service', 25.00, 1, NOW(), NOW()),
(UUID_TO_BIN('22222222-2222-2222-2222-222222222222'), 'Breakfast Package', 'Daily continental breakfast included', 15.00, 1, NOW(), NOW()),
(UUID_TO_BIN('33333333-3333-3333-3333-333333333333'), 'Room Service', '24/7 room service with premium menu', 35.00, 1, NOW(), NOW()),
(UUID_TO_BIN('44444444-4444-4444-4444-444444444444'), 'Laundry Service', 'Professional laundry and dry cleaning service', 20.00, 1, NOW(), NOW()),
(UUID_TO_BIN('55555555-5555-5555-5555-555555555555'), 'Spa Package', 'Relaxing spa treatment and massage', 80.00, 1, NOW(), NOW()),
(UUID_TO_BIN('66666666-6666-6666-6666-666666666666'), 'City Tour', 'Guided city tour with transportation', 45.00, 1, NOW(), NOW()),
(UUID_TO_BIN('77777777-7777-7777-7777-777777777777'), 'WiFi Premium', 'High-speed internet with unlimited data', 10.00, 1, NOW(), NOW()),
(UUID_TO_BIN('88888888-8888-8888-8888-888888888888'), 'Late Checkout', 'Extended checkout time until 2 PM', 15.00, 1, NOW(), NOW());
