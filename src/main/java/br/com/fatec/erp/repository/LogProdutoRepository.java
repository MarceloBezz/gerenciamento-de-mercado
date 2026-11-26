package br.com.fatec.erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.fatec.erp.model.LogProduto;

@Repository
public interface LogProdutoRepository extends JpaRepository<LogProduto, Long> {
    @Query("""
            SELECT log
            FROM LogProduto log
            WHERE log.produtoId = :produtoId
              AND log.valorAntigo <> log.valorNovo
            ORDER BY log.dataOperacao DESC, log.id DESC
            """)
    List<LogProduto> buscarHistoricoDePreco(@Param("produtoId") Long produtoId);
}