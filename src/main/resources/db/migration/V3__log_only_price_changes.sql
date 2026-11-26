CREATE OR REPLACE FUNCTION LOG_ALTERACAO_PRODUTO()
RETURNS TRIGGER AS $$
BEGIN
    IF OLD.VALOR IS DISTINCT FROM NEW.VALOR THEN
        INSERT INTO LOG_PRODUTOS (
            PRODUTO_ID,
            OPERACAO,
            VALOR_ANTIGO,
            VALOR_NOVO
        )
        VALUES (
            OLD.ID,
            'UPDATE',
            OLD.VALOR,
            NEW.VALOR
        );
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;