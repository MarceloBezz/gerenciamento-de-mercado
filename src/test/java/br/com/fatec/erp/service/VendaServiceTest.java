package br.com.fatec.erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import br.com.fatec.erp.model.dto.ResumoVendasDia;
import br.com.fatec.erp.repository.EstoqueRepository;
import br.com.fatec.erp.repository.ProdutoRepository;
import br.com.fatec.erp.repository.UsuarioRepository;
import br.com.fatec.erp.repository.VendaRepository;

class VendaServiceTest {
    @Test
    void calculaTicketMedioComDuasCasasDecimais() {
        VendaRepository vendaRepository = mock(VendaRepository.class);
        VendaService service = criarService(vendaRepository);

        when(vendaRepository.countByDataVenda(any(LocalDate.class))).thenReturn(3L);
        when(vendaRepository.somaTotalPorPeriodo(any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(new BigDecimal("10.00"));

        ResumoVendasDia resumo = service.buscarResumoDiario();

        assertEquals(3L, resumo.quantidadeVendas());
        assertEquals(new BigDecimal("10.00"), resumo.faturamentoTotal());
        assertEquals(new BigDecimal("3.33"), resumo.ticketMedio());
    }

    @Test
    void retornaValoresZeradosQuandoNaoHaVendasNoDia() {
        VendaRepository vendaRepository = mock(VendaRepository.class);
        VendaService service = criarService(vendaRepository);

        when(vendaRepository.countByDataVenda(any(LocalDate.class))).thenReturn(0L);
        when(vendaRepository.somaTotalPorPeriodo(any(LocalDate.class), any(LocalDate.class)))
                .thenReturn(BigDecimal.ZERO);

        ResumoVendasDia resumo = service.buscarResumoDiario();

        assertEquals(0L, resumo.quantidadeVendas());
        assertEquals(BigDecimal.ZERO, resumo.faturamentoTotal());
        assertEquals(BigDecimal.ZERO, resumo.ticketMedio());
    }

    private VendaService criarService(VendaRepository vendaRepository) {
        return new VendaService(
                vendaRepository,
                mock(ProdutoRepository.class),
                mock(UsuarioRepository.class),
                mock(EstoqueRepository.class),
                mock(AuditoriaService.class));
    }
}
