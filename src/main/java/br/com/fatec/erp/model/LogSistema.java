package br.com.fatec.erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "logs_sistema")
public class LogSistema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "data_hora", nullable = false)
    private Instant dataHora;

    @Column(name = "usuario_nome", length = 100)
    private String usuarioNome;

    @Column(nullable = false, length = 80)
    private String acao;

    @Column(nullable = false, length = 240)
    private String detalhes;

    protected LogSistema() {
    }

    public LogSistema(String usuarioNome, String acao, String detalhes) {
        this.dataHora = Instant.now();
        this.usuarioNome = usuarioNome == null ? null : limitar(usuarioNome, 100);
        this.acao = limitar(acao, 80);
        this.detalhes = limitar(detalhes, 240);
    }

    private static String limitar(String valor, int tamanho) {
        if (valor == null || valor.isBlank()) {
            return "";
        }
        return valor.length() <= tamanho ? valor : valor.substring(0, tamanho);
    }

    public Long getId() { return id; }
    public Instant getDataHora() { return dataHora; }
    public String getUsuarioNome() { return usuarioNome; }
    public String getAcao() { return acao; }
    public String getDetalhes() { return detalhes; }
}
