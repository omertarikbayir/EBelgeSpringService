CREATE TABLE IF NOT EXISTS ebelge_documents (
    id BIGSERIAL PRIMARY KEY,
    uuid VARCHAR(255) NOT NULL UNIQUE,
    document_type VARCHAR(50) NOT NULL,
    xml_content TEXT,
    status VARCHAR(50),
    created_at TIMESTAMP
);
