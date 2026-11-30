CREATE TABLE simulacoes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id INTEGER NOT NULL,
    valor REAL NOT NULL,
    prazo_meses INTEGER NOT NULL,
    produto_id INTEGER NOT NULL,
    valor_final REAL NOT NULL,
    rentabilidade_efetiva REAL NOT NULL,
    data_simulacao TEXT NOT NULL,
    FOREIGN KEY (produto_id) REFERENCES produtos(id)
);
