-- V11: Create review table (depends on property)
CREATE TABLE IF NOT EXISTS review (
    review_id BINARY(16) NOT NULL,
    property_id BINARY(16) NOT NULL,
    guest_name VARCHAR(200) NOT NULL,
    guest_email VARCHAR(100) NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    comment TEXT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT pk_review PRIMARY KEY (review_id),
    CONSTRAINT fk_review_property FOREIGN KEY (property_id) REFERENCES property (property_id) ON DELETE CASCADE
);
