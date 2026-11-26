package br.com.fatec.erp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "log_produtos")
public class LogProduto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "produto_id")
    private Long produtoId;

    private String operacao;

    @Column(name = "data_operacao")
    private LocalDateTime dataOperacao;

    @Column(name = "valor_antigo")
    private BigDecimal valorAntigo;

    @Column(name = "valor_novo")
    private BigDecimal valorNovo;

    protected LogProduto() {
    }

    public LogProduto(Long produtoId, LocalDateTime dataOperacao, BigDecimal valorAntigo, BigDecimal valorNovo) {
        this.produtoId = produtoId;
        this.operacao = "UPDATE";
        this.dataOperacao = dataOperacao;
        this.valorAntigo = valorAntigo;
        this.valorNovo = valorNovo;
    }

    public Long getId() {
        return id;
    }

    public Long getProdutoId() {
        return produtoId;
    }

    public String getOperacao() {
        return operacao;
    }

    public LocalDateTime getDataOperacao() {
        return dataOperacao;
    }

    public BigDecimal getValorAntigo() {
        return valorAntigo;
    }

    public BigDecimal getValorNovo() {
        return valorNovo;
    }
}