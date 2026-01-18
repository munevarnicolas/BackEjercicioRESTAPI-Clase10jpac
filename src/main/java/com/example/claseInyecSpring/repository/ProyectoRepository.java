package com.example.claseInyecSpring.repository;


import com.example.claseInyecSpring.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
}