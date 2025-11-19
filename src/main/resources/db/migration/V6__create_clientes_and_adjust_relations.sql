CREATE TABLE clientes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    perfil_risco TEXT NOT NULL DEFAULT 'NAO_CLASSIFICADO'
);

-- sqllite nao suporta alter table para adicionar foreign key, entao recriamos a tabela investimentos
DROP TABLE IF EXISTS simulacoes;

CREATE TABLE simulacoes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id INTEGER NOT NULL,
    valor REAL NOT NULL,
    prazo_meses INTEGER NOT NULL,
    produto_id INTEGER NOT NULL,
    valor_final REAL NOT NULL,
    rentabilidade_efetiva REAL NOT NULL,
    data_simulacao TEXT NOT NULL,
    FOREIGN KEY (produto_id) REFERENCES produtos(id),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);

-- Recria a tabela investimentos para adicionar a foreign key de cliente_id
DROP TABLE IF EXISTS investimentos;

CREATE TABLE investimentos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    cliente_id INTEGER NOT NULL,
    produto_id INTEGER NOT NULL,
    valor REAL NOT NULL,
    data TEXT NOT NULL,
    FOREIGN KEY (produto_id) REFERENCES produtos(id),
    FOREIGN KEY (cliente_id) REFERENCES clientes(id)
);