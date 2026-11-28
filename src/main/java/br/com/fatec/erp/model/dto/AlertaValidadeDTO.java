package br.com.fatec.erp.model.dto;

import java.time.LocalDate;

public record AlertaValidadeDTO(
        Long produtoId,
        String nomeProduto,
        Integer estoqueAtual,
        LocalDate validadeProxima
) {
}