
CREATE TABLE produtos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    tipo TEXT NOT NULL,
    rentabilidade REAL NOT NULL,
    risco TEXT NOT NULL
);

INSERT INTO produtos (nome, tipo, rentabilidade, risco)
VALUES ('CDB Caixa 2026', 'CDB', 0.12, 'Baixo');

INSERT INTO produtos (nome, tipo, rentabilidade, risco)
VALUES ('LCI Habitação 2027', 'LCI', 0.10, 'Baixo');

INSERT INTO produtos (nome, tipo, rentabilidade, risco)
VALUES ('LCA Agronegócio 2028', 'LCA', 0.11, 'Medio');

INSERT INTO produtos (nome, tipo, rentabilidade, risco)
VALUES ('Tesouro Selic 2025', 'TESOURO_DIRETO', 0.09, 'Baixo');

INSERT INTO produtos (nome, tipo, rentabilidade, risco)
VALUES ('Fundo Multimercado XP', 'FUNDO', 0.15, 'Alto');