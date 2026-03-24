package com.example.exercicio08departamento.repository;

import com.example.exercicio08departamento.model.DepartamentoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRepository extends JpaRepository<DepartamentoModel, Long> {
}


