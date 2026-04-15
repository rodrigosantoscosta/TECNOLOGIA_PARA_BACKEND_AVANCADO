package com.jb.supermercado.produto.service;


import com.jb.supermercado.produto.dto.ProdutoRequestRecord;
import com.jb.supermercado.produto.dto.ProdutoResponseRecord;
import com.jb.supermercado.produto.entity.ProdutoEntity;
import com.jb.supermercado.produto.mapper.ProdutoMapperRecord;
import com.jb.supermercado.produto.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List<ProdutoResponseRecord> listarProdutos() {
        List<ProdutoEntity> produtos = this.produtoRepository.findAll();
        return ProdutoMapperRecord.entidadeParaResponseRecordList(produtos);
    }

    public ProdutoResponseRecord buscarProdutoPorId(Long id) {
        ProdutoEntity produtoEntity = this.produtoRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Produto nao Encontrado"));
        return ProdutoMapperRecord.entidadeParaResponse(produtoEntity);
    }

    public void cadastrarProduto(ProdutoRequestRecord produtoRequest) {
        ProdutoEntity produtoEntity = ProdutoMapperRecord.requestParaEntidade(produtoRequest);
//        if (produtoRepository.existsByNome((produtoEntity.getNome()))){
//            throw new RuntimeException("Produto nao Encontrado");
//        }
        this.produtoRepository.save(produtoEntity);
    }

    public void atualizarProduto(Long id, ProdutoRequestRecord produtoRequest) {
        ProdutoEntity produtoEntity = this.produtoRepository.findById(id).orElseThrow(() ->
                new RuntimeException("Produto nao Encontrado"));
        produtoEntity.setNome(produtoRequest.nome());
        produtoEntity.setCodigoBarras(produtoRequest.codigoBarras());
        produtoEntity.setPreco(produtoRequest.preco());
        produtoEntity.setQuantidadeEstoque(produtoRequest.quantidadeEstoque());
        this.produtoRepository.save(produtoEntity);
    }

    public void removerProduto(Long id) {
        this.produtoRepository.deleteById(id);
    }
}
