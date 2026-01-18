package com.example.claseInyecSpring.repository;

import com.example.claseInyecSpring.model.Direccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DireccionRepository extends JpaRepository<Direccion, Long> {
}