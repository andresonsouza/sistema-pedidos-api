package com.sistemapedidos.api.repositories;

import com.sistemapedidos.api.domain.Categoria;
import com.sistemapedidos.api.domain.Estado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoRepository extends JpaRepository<Estado,Integer> {


}
