package br.com.fatec.erp.model.dto;

import java.math.BigDecimal;

public record ResumoVendasDia(
        long quantidadeVendas,
        BigDecimal faturamentoTotal,
        BigDecimal ticketMedio
) {
}
