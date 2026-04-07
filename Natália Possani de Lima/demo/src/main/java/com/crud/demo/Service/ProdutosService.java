package com.crud.demo.Service;

import com.crud.demo.Model.Produtos;
import com.crud.demo.Repository.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutosService {

    @Autowired
    private ProdutosRepository produtosRepository;

    //get
    public List<Produtos> findAll() {
        return produtosRepository.findAll();
    }

    //getbyid
    public Optional<Produtos> findById(Long id) {
        return produtosRepository.findById(id);
    }

    //delete
    public void deleteById(Long id) {
        produtosRepository.deleteById(id);
    }

    //post
    public Produtos criar(Produtos produtosModel) {
        return produtosRepository.save(produtosModel);
    }

    //put
    public Produtos atualizar(Produtos produtosModel, Long id) {
        Produtos model = produtosRepository.getById(id);
        model.setNome(produtosModel.getNome());
        model.setStatus(produtosModel.getStatus());
        model.setPreco(produtosModel.getPreco());
        model.setDescricao(produtosModel.getDescricao());
        return produtosRepository.save(model);
    }

}
