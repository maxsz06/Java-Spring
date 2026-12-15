package com.maxwillian.gopark.controller;


import com.maxwillian.gopark.database.model.ProdutoEntity;
import com.maxwillian.gopark.dto.ProdutoDto;
import com.maxwillian.gopark.service.ProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/produtos")
@RequiredArgsConstructor

public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProdutoEntity> findAll(){
        return produtoService.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoEntity createProduct (@RequestBody ProdutoDto produtoDto){
        return  produtoService.createProduct(produtoDto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProdutoEntity updateProduct(@PathVariable("id") Integer id,
                                       @RequestBody ProdutoDto produtoDto){
        return produtoService.atualizarProduto(produtoDto, id);
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable("id") Integer id) {
        produtoService.removerProduto(id);
    }
}
