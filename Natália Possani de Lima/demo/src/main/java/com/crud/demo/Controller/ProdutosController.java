package com.crud.demo.Controller;

import com.crud.demo.Model.Produtos;
import com.crud.demo.Service.ProdutosService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutosController {

    @Autowired
    private ProdutosService produtosService;

    //get
    @GetMapping
    public ResponseEntity<List<Produtos>> buscar(){
        List<Produtos> request = produtosService.findAll();
        return ResponseEntity.ok().body(request);
    }

    //getById
    @GetMapping("/{id}")
    public Optional<Produtos> buscarPorId(@PathVariable Long id){
        return produtosService.findById(id);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id) {
        produtosService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    //post
    @PostMapping
    public ResponseEntity<Produtos> criar(@RequestBody Produtos produtos) {
        Produtos request = produtosService.criar(produtos);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(request.getId()).toUri();
        return ResponseEntity.created(uri).body(request);
    }

    //put
    @PutMapping("/{id}")
    public Produtos atualizar(@PathVariable Long id, @RequestBody Produtos produtos) {
        return produtosService.atualizar(produtos, id);
    }

}
