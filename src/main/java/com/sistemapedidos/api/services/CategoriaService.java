package com.sistemapedidos.api.services;

import com.sistemapedidos.api.domain.Categoria;
import com.sistemapedidos.api.repositories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repo;

    public Categoria buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

}
