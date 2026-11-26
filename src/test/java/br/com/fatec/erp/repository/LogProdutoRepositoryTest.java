package br.com.fatec.erp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import br.com.fatec.erp.model.LogProduto;
import br.com.fatec.erp.model.Produto;

@DataJpaTest
class LogProdutoRepositoryTest {
    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private LogProdutoRepository logProdutoRepository;

    @Test
    void retornaSomenteAlteracoesDePrecoDoProdutoEmOrdemDecrescente() {
        Produto produto = entityManager.persistAndFlush(new Produto("Produto histórico", 10.0, "Teste"));
        Produto outroProduto = entityManager.persistAndFlush(new Produto("Outro produto", 20.0, "Teste"));

        entityManager.persist(new LogProduto(produto.getId(), LocalDateTime.parse("2026-01-01T10:00:00"),
                new BigDecimal("8.00"), new BigDecimal("10.00")));
        entityManager.persist(new LogProduto(produto.getId(), LocalDateTime.parse("2026-02-01T10:00:00"),
                new BigDecimal("10.00"), new BigDecimal("12.00")));
        entityManager.persist(new LogProduto(produto.getId(), LocalDateTime.parse("2026-03-01T10:00:00"),
                new BigDecimal("12.00"), new BigDecimal("12.00")));
        entityManager.persist(new LogProduto(outroProduto.getId(), LocalDateTime.parse("2026-04-01T10:00:00"),
                new BigDecimal("20.00"), new BigDecimal("21.00")));
        entityManager.flush();

        List<LogProduto> historico = logProdutoRepository.buscarHistoricoDePreco(produto.getId());

        assertEquals(2, historico.size());
        assertEquals(new BigDecimal("10.00"), historico.get(0).getValorAntigo());
        assertEquals(new BigDecimal("12.00"), historico.get(0).getValorNovo());
        assertEquals(new BigDecimal("8.00"), historico.get(1).getValorAntigo());
        assertEquals(new BigDecimal("10.00"), historico.get(1).getValorNovo());
    }
}