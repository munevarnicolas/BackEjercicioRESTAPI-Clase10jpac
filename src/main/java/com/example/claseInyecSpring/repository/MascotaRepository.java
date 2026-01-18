package com.example.claseInyecSpring.repository;

import com.example.claseInyecSpring.model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MascotaRepository extends JpaRepository<Mascota, Long> {
}