package br.com.fatec.erp.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record HistoricoPrecoDTO(
        LocalDateTime dataOperacao,
        BigDecimal valorAntigo,
        BigDecimal valorNovo
) {
}