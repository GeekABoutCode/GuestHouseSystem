-- V6: Create photo table (depends on property)
CREATE TABLE IF NOT EXISTS photo (
    photo_id BINARY(16) NOT NULL,
    property_id BINARY(16) NOT NULL,
    photo_url VARCHAR(255) NOT NULL,
    caption VARCHAR(255) NULL,
    CONSTRAINT pk_photo PRIMARY KEY (photo_id),
    CONSTRAINT fk_photo_property FOREIGN KEY (property_id) REFERENCES property (property_id) ON DELETE CASCADE
);
