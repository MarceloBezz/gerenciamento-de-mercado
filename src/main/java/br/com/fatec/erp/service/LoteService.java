package br.com.fatec.erp.service;

import br.com.fatec.erp.exception.LoteInvalidoException;
import br.com.fatec.erp.model.Estoque;
import br.com.fatec.erp.model.Lote;
import br.com.fatec.erp.model.Produto;
import br.com.fatec.erp.model.Usuario;
import br.com.fatec.erp.model.dto.AlertaValidadeDTO;
import br.com.fatec.erp.model.dto.LoteDTO;
import br.com.fatec.erp.repository.EstoqueRepository;
import br.com.fatec.erp.repository.LoteRepository;
import br.com.fatec.erp.repository.ProdutoRepository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoteService {
    private final LoteRepository loteRepository;
    private final ProdutoRepository produtoRepository;
    private final EstoqueRepository estoqueRepository;
    private final AuditoriaService auditoriaService;

    public LoteService(LoteRepository loteRepository, ProdutoRepository produtoRepository, EstoqueRepository estoqueRepository,
                       AuditoriaService auditoriaService) {
        this.loteRepository = loteRepository;
        this.produtoRepository = produtoRepository;
        this.estoqueRepository = estoqueRepository;
        this.auditoriaService = auditoriaService;
    }

    @Transactional
    public Lote cadastrar(LoteDTO dto, Usuario autor) {
        if (dto.quantidade() == null || dto.quantidade() <= 0) {
            throw new LoteInvalidoException("Erro: A quantidade do lote precisa ser maior que zero!");
        }
        Produto produto = produtoRepository.findById(dto.produtoID())
                .orElseThrow(() -> new RuntimeException("Produto não encontrado!"));

        Lote lote = loteRepository.save(new Lote(dto, produto));
        Estoque estoque = estoqueRepository.findByProduto(produto).get();
        estoque.setQuantidade(estoque.getQuantidade() + dto.quantidade());
        auditoriaService.registrar(autor, "Lote registrado",
                "Lote #" + lote.getId() + " registrado para o produto #" + produto.getId() + ".");
        return lote;
    }

    public List<AlertaValidadeDTO> buscarAlertasValidadeProxima() {
        LocalDate hoje = LocalDate.now();
        return loteRepository.buscarProdutosComValidadeEntre(hoje, hoje.plusDays(30));
    }

    @Transactional
    public void substituirLote(Long id, LoteDTO dto) {
        Lote lote = loteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lote não encontrado!"));
        Lote novoLote = new Lote(dto, lote.getProduto());

        Estoque estoque = estoqueRepository.findByProduto(lote.getProduto()).orElseThrow();
        estoque.setQuantidade(estoque.getQuantidade() + (novoLote.getQuantidade() - lote.getQuantidade()));

        loteRepository.delete(lote);
        loteRepository.save(novoLote);
    }
}
