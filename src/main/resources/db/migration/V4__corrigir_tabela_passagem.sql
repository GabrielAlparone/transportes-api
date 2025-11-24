-- ============================================================
-- V4 - Correção da tabela passagem
-- Remove FK antiga e coluna assento_id
-- ============================================================

ALTER TABLE passagem
DROP FOREIGN KEY passagem_ibfk_3;

ALTER TABLE passagem
DROP COLUMN assento_id;
