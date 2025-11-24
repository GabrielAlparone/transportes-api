ALTER TABLE assento
ADD COLUMN viagem_id BIGINT NULL,
ADD CONSTRAINT fk_assento_viagem
    FOREIGN KEY (viagem_id) REFERENCES viagem(id);
