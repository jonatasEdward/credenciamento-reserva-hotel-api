package com.senai.jonatas.gerenciamentoreservahotel.repository;

import com.senai.jonatas.gerenciamentoreservahotel.entity.DetalhesEstadia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DetalhesEstadiaRepository extends JpaRepository<DetalhesEstadia,Long> {
}
