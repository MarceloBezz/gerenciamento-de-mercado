package br.com.fatec.erp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.com.fatec.erp.model.dto.HistoricoPrecoDTO;
import br.com.fatec.erp.repository.LogProdutoRepository;
import br.com.fatec.erp.repository.ProdutoRepository;

@Service
public class HistoricoPrecoService {
    private final ProdutoRepository produtoRepository;
    private final LogProdutoRepository logProdutoRepository;

    public HistoricoPrecoService(ProdutoRepository produtoRepository, LogProdutoRepository logProdutoRepository) {
        this.produtoRepository = produtoRepository;
        this.logProdutoRepository = logProdutoRepository;
    }

    public Optional<List<HistoricoPrecoDTO>> consultar(Long produtoId) {
        if (!produtoRepository.existsById(produtoId)) {
            return Optional.empty();
        }

        List<HistoricoPrecoDTO> historico = logProdutoRepository.buscarHistoricoDePreco(produtoId).stream()
                .map(log -> new HistoricoPrecoDTO(
                        log.getDataOperacao(),
                        log.getValorAntigo(),
                        log.getValorNovo()))
                .toList();

        return Optional.of(historico);
    }
}