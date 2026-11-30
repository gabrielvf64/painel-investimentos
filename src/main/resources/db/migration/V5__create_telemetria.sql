CREATE TABLE telemetria (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nome_servico TEXT NOT NULL,
    tempo_resposta_ms INTEGER NOT NULL,
    data_chamada TEXT NOT NULL
);

CREATE INDEX idx_telemetria_servico_data
    ON telemetria (nome_servico, data_chamada);
