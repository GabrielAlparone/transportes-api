ALTER TABLE motorista
DROP COLUMN km_para_troca;

ALTER TABLE motorista
ADD COLUMN horas_descanso INT NOT NULL DEFAULT 0;
