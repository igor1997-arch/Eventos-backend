CREATE EXTENSION IF NOT EXISTS "pgcrypto";


CREATE TABLE coupon(
    id UUID DEFAULT gen_random_uuid() PRIMARY KEY,
    code INTEGER NOT NULL,
    discount VARCHAR(12) NOT NULL,
    valid TIMESTAMP NOT NULL,
    event_id UUID,
    FOREIGN KEY (event_id) REFERENCES (event_id) ON DELETE CASCADE
)
