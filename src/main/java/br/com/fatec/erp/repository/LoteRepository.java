package br.com.fatec.erp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.fatec.erp.model.Lote;
import br.com.fatec.erp.model.dto.AlertaValidadeDTO;

public interface LoteRepository extends JpaRepository<Lote, Long> {
    @Query("""
	    SELECT new br.com.fatec.erp.model.dto.AlertaValidadeDTO(
		p.id,
		p.nome,
		e.quantidade,
		MIN(l.validade)
	    )
	    FROM Lote l
	    JOIN l.produto p
	    JOIN Estoque e ON e.produto = p
	    WHERE l.validade BETWEEN :inicio AND :fim
	    GROUP BY p.id, p.nome, e.quantidade
	    ORDER BY MIN(l.validade)
	    """)
    List<AlertaValidadeDTO> buscarProdutosComValidadeEntre(
	    @Param("inicio") LocalDate inicio,
	    @Param("fim") LocalDate fim);
}
