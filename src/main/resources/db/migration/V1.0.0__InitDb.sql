-- 1. Tabla de Conductores
CREATE TABLE delivery_persons (
    id UUID PRIMARY KEY,
    document_number VARCHAR(20) NOT NULL UNIQUE,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    transport_type VARCHAR(50),
    license_plate VARCHAR(20),
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP
);

-- 2. Tabla de Envíos
CREATE TABLE shipments (
    code UUID PRIMARY KEY,
    customer_id VARCHAR(50) NOT NULL UNIQUE,
    delivery_person_id UUID REFERENCES delivery_persons(id), -- FK
    tracking_number VARCHAR(50) NOT NULL UNIQUE,
    status VARCHAR(50),
    service_type VARCHAR(50),
    origin_address TEXT,
    destination_address TEXT,
    pickup_time TIMESTAMP,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);

-- 3. Tabla de Ítems
CREATE TABLE shipment_items (
    id UUID PRIMARY KEY,
    shipment_id UUID NOT NULL REFERENCES shipments(code), -- FK Obligatoria
    item_type VARCHAR(50),
    weight NUMERIC(10, 2),
    is_fragile BOOLEAN,
    calculated_cost NUMERIC(10, 2)
);