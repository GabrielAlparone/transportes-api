-- Correção: adicionar coluna passageiro_id na tabela assento

ALTER TABLE assento
    ADD COLUMN passageiro_id BIGINT NULL AFTER viagem_id;

ALTER TABLE assento
    ADD CONSTRAINT fk_assento_passageiro
        FOREIGN KEY (passageiro_id) REFERENCES passageiro(id);
