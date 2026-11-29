CREATE TABLE logs_sistema (
    id BIGSERIAL PRIMARY KEY,
    data_hora TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    usuario_nome VARCHAR(100),
    acao VARCHAR(80) NOT NULL,
    detalhes VARCHAR(240) NOT NULL
);

CREATE INDEX idx_logs_sistema_data_hora_id
    ON logs_sistema (data_hora DESC, id DESC);

-- Importa o histórico de preços legado; os registros antigos não armazenam o usuário.
INSERT INTO logs_sistema (data_hora, usuario_nome, acao, detalhes)
SELECT COALESCE(data_operacao AT TIME ZONE 'UTC', CURRENT_TIMESTAMP),
       NULL,
       'Preço de produto alterado',
       CONCAT('Produto #', produto_id, ': preço ', valor_antigo, ' → ', valor_novo, '.')
FROM log_produtos
WHERE valor_antigo IS DISTINCT FROM valor_novo;
