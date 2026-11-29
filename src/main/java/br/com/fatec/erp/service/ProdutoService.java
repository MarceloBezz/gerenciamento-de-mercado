package br.com.fatec.erp.service;

import java.util.List;

import br.com.fatec.erp.exception.ProdutoNaoEncontradoException;
import br.com.fatec.erp.model.Estoque;
import br.com.fatec.erp.model.Usuario;
import br.com.fatec.erp.model.dto.ProdutoDTO;
import br.com.fatec.erp.repository.EstoqueRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import br.com.fatec.erp.model.Produto;
import br.com.fatec.erp.repository.ProdutoRepository;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final EstoqueRepository estoqueRepository;
    private final AuditoriaService auditoriaService;

    public ProdutoService(ProdutoRepository produtoRepository, EstoqueRepository estoqueRepository,
                          AuditoriaService auditoriaService) {
        this.produtoRepository = produtoRepository;
        this.estoqueRepository = estoqueRepository;
        this.auditoriaService = auditoriaService;
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    @Transactional
    public Produto salvarProduto(ProdutoDTO dto, Usuario autor) {
        Produto produto = new Produto(dto.nome(), dto.valor(), dto.descricao());
        Estoque estoque = new Estoque(produto, 0, dto.quantidadeMinimaEstoque());
        estoqueRepository.save(estoque);
        Produto salvo = produtoRepository.save(produto);
        auditoriaService.registrar(autor, "Produto cadastrado", "Produto #" + salvo.getId() + " cadastrado.");
        return salvo;
    }

    public void deletarProduto(Long id) {
        produtoRepository.deleteById(id);
    }

    public ProdutoDTO buscarPorId(Long id) throws ProdutoNaoEncontradoException {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new ProdutoNaoEncontradoException(""));
        Estoque estoque = estoqueRepository.findByProduto(produto).orElseThrow();
        return new ProdutoDTO(produto.getNome(), produto.getValor(), produto.getDescricao(), estoque.getQuantidadeMinima(), produto.getId());
    }

    @Transactional
    public void alterarProduto(ProdutoDTO dto, Usuario autor) throws ProdutoNaoEncontradoException {
        Produto produto = produtoRepository.findById(dto.id()).orElseThrow(() -> new ProdutoNaoEncontradoException(""));
        Estoque estoque = estoqueRepository.findByProduto(produto).orElseThrow();
        produto.setValor(dto.valor());
        estoque.setQuantidadeMinima(dto.quantidadeMinimaEstoque());
        auditoriaService.registrar(autor, "Produto atualizado", "Produto #" + dto.id() + " atualizado.");
    }
}

