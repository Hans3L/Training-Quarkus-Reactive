-- Insertar un Conductor de MOTO (Con placa)
-- ID Fijo: 11111111-1111-1111-1111-111111111111
INSERT INTO delivery_persons
(id, document_number, first_name, last_name, email, phone, transport_type, license_plate, available, created_at)
VALUES
('11111111-1111-1111-1111-111111111111', '45891234', 'Carlos', 'Mendoza', 'carlos.moto@driver.com', '+51987654321', 'MOTORCYCLE', '8234-5B', true, CURRENT_TIMESTAMP);

-- Insertar un Conductor de BICICLETA (Sin placa)
-- ID Fijo: 22222222-2222-2222-2222-222222222222
INSERT INTO delivery_persons
(id, document_number, first_name, last_name, email, phone, transport_type, license_plate, available, created_at)
VALUES
('22222222-2222-2222-2222-222222222222', '72109876', 'Ana', 'Salazar', 'ana.bici@driver.com', '+51912345678', 'BICYCLE', NULL, true, CURRENT_TIMESTAMP);

-- Insertar un Conductor de VAN (Ocupado / No disponible)
-- ID Fijo: 33333333-3333-3333-3333-333333333333
INSERT INTO delivery_persons
(id, document_number, first_name, last_name, email, phone, transport_type, license_plate, available, created_at)
VALUES
('33333333-3333-3333-3333-333333333333', '10293847', 'Jorge', 'Ramirez', 'jorge.van@driver.com', '+51998877665', 'VAN', 'AVH-123', false, CURRENT_TIMESTAMP);