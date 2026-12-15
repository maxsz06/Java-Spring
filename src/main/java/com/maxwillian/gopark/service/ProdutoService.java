package com.maxwillian.gopark.service;

import com.maxwillian.gopark.database.model.ProdutoEntity;
import com.maxwillian.gopark.dto.ProdutoDto;
import com.maxwillian.gopark.exception.NotFoundExepction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    private final List<ProdutoEntity> produtos = new ArrayList<>(List.of(
            ProdutoEntity.builder()
                    .id(1)
                    .nome("Notebook")
                    .preco(BigDecimal.valueOf(5000))
                    .quantidade(10)
                    .build(),

            ProdutoEntity.builder()
                    .id(2)
                    .nome("Iphone")
                    .preco(BigDecimal.valueOf(7000))
                    .quantidade(10)
                    .build(),

            ProdutoEntity.builder()
                    .id(3)
                    .nome("Mouse")
                    .preco(BigDecimal.valueOf(500))
                    .quantidade(10)
                    .build()
    ));

    public synchronized List<ProdutoEntity> findAll() {
        return new ArrayList<>(produtos);
    }

    public synchronized ProdutoEntity createProduct(ProdutoDto produtoDto) {
        int proximoId = produtos.stream()
                .mapToInt(ProdutoEntity::getId)
                .max()
                .orElse(0) + 1;

        ProdutoEntity novoProduto = ProdutoEntity.builder()
                .id(proximoId)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

        produtos.add(novoProduto);
        return novoProduto;
    }

    public synchronized ProdutoEntity atualizarProduto(ProdutoDto produtoDto, Integer id) {
        ProdutoEntity produto = produtos.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundExepction("Produto não encontrado"));

        produto.setNome(produtoDto.getNome());
        produto.setPreco(produtoDto.getPreco());
        produto.setQuantidade(produtoDto.getQuantidade());

        return produto;
    }

    public synchronized void removerProduto(Integer id) {
        produtos.removeIf(p -> p.getId().equals(id));
    }
}
