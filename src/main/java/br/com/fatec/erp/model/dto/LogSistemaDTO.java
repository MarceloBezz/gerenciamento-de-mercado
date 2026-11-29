package br.com.fatec.erp.model.dto;

public record LogSistemaDTO(String dataHora, String usuario, String acao, String detalhes) {
}
