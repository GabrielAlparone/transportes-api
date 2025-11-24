ALTER TABLE assento
ADD COLUMN passageiro_id BIGINT NULL,
ADD CONSTRAINT fk_assento_passageiro
    FOREIGN KEY (passageiro_id) REFERENCES passageiro(id);
