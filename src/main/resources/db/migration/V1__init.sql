-- ============================================================
-- V1 - Estrutura inicial do banco "transportes"
-- ============================================================

-- ============================================================
-- TABELA ÔNIBUS
-- ============================================================
CREATE TABLE onibus (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    placa VARCHAR(20) NOT NULL,
    tipo VARCHAR(20) NOT NULL,
    capacidade INT NOT NULL,
    km_atual INT NOT NULL,
    km_ultima_revisao INT NOT NULL
);

-- ============================================================
-- TABELA MOTORISTA
-- ============================================================
CREATE TABLE motorista (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    horas_dirigidas INT NOT NULL,
    km_desde_troca INT NOT NULL,
    km_para_troca INT NOT NULL,
    disponivel BOOLEAN NOT NULL
);

-- ============================================================
-- TABELA PASSAGEIRO
-- ============================================================
CREATE TABLE passageiro (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    documento VARCHAR(30) NOT NULL
);

-- ============================================================
-- TABELA ROTA
-- ============================================================
CREATE TABLE rota (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    origem VARCHAR(120) NOT NULL,
    destino VARCHAR(120) NOT NULL,
    distancia_total INT NOT NULL
);

-- ============================================================
-- TABELA PARADA
-- ============================================================
CREATE TABLE parada (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(120) NOT NULL,
    km_da_origem INT NOT NULL,
    rota_id BIGINT NOT NULL,
    FOREIGN KEY (rota_id) REFERENCES rota(id)
);

-- ============================================================
-- TABELA ASSENTO
-- ============================================================
CREATE TABLE assento (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    numero VARCHAR(10) NOT NULL,
    onibus_id BIGINT NOT NULL,
    FOREIGN KEY (onibus_id) REFERENCES onibus(id)
);

-- ============================================================
-- TABELA VIAGEM
-- ============================================================
CREATE TABLE viagem (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    onibus_id BIGINT NOT NULL,
    motorista_id BIGINT NOT NULL,
    rota_id BIGINT NOT NULL,
    data DATE NOT NULL,
    
    FOREIGN KEY (onibus_id) REFERENCES onibus(id),
    FOREIGN KEY (motorista_id) REFERENCES motorista(id),
    FOREIGN KEY (rota_id) REFERENCES rota(id)
);

-- ============================================================
-- TABELA PASSAGEM
-- ============================================================
CREATE TABLE passagem (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    passageiro_id BIGINT NOT NULL,
    viagem_id BIGINT NOT NULL,
    assento_id BIGINT NOT NULL,
    preco DOUBLE NOT NULL,
    tipo_pagamento VARCHAR(20) NOT NULL,

    FOREIGN KEY (passageiro_id) REFERENCES passageiro(id),
    FOREIGN KEY (viagem_id) REFERENCES viagem(id),
    FOREIGN KEY (assento_id) REFERENCES assento(id)
);
