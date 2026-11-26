package br.com.fatec.erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.junit.jupiter.api.Test;

import br.com.fatec.erp.model.LogProduto;
import br.com.fatec.erp.model.dto.HistoricoPrecoDTO;
import br.com.fatec.erp.repository.LogProdutoRepository;
import br.com.fatec.erp.repository.ProdutoRepository;

class HistoricoPrecoServiceTest {
    @Test
    void converteEventosEmDtosParaProdutoExistente() {
        ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
        LogProdutoRepository logProdutoRepository = mock(LogProdutoRepository.class);
        HistoricoPrecoService service = new HistoricoPrecoService(produtoRepository, logProdutoRepository);
        LocalDateTime dataOperacao = LocalDateTime.parse("2026-03-01T10:00:00");
        LogProduto evento = new LogProduto(7L, dataOperacao, new BigDecimal("8.00"), new BigDecimal("10.00"));

        when(produtoRepository.existsById(7L)).thenReturn(true);
        when(logProdutoRepository.buscarHistoricoDePreco(7L)).thenReturn(List.of(evento));

        var resultado = service.consultar(7L);

        assertEquals(List.of(new HistoricoPrecoDTO(dataOperacao, new BigDecimal("8.00"), new BigDecimal("10.00"))),
                resultado.orElseThrow());
    }

    @Test
    void retornaListaVaziaQuandoProdutoNaoTemAlteracoes() {
        ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
        LogProdutoRepository logProdutoRepository = mock(LogProdutoRepository.class);
        HistoricoPrecoService service = new HistoricoPrecoService(produtoRepository, logProdutoRepository);

        when(produtoRepository.existsById(7L)).thenReturn(true);
        when(logProdutoRepository.buscarHistoricoDePreco(7L)).thenReturn(List.of());

        var resultado = service.consultar(7L);

        assertTrue(resultado.isPresent());
        assertTrue(resultado.orElseThrow().isEmpty());
    }

    @Test
    void retornaVazioQuandoProdutoNaoExiste() {
        ProdutoRepository produtoRepository = mock(ProdutoRepository.class);
        LogProdutoRepository logProdutoRepository = mock(LogProdutoRepository.class);
        HistoricoPrecoService service = new HistoricoPrecoService(produtoRepository, logProdutoRepository);

        when(produtoRepository.existsById(7L)).thenReturn(false);

        var resultado = service.consultar(7L);

        assertTrue(resultado.isEmpty());
        verify(produtoRepository).existsById(7L);
        verifyNoInteractions(logProdutoRepository);
    }
}