package com.example.claseInyecSpring.service;

import com.example.claseInyecSpring.model.Direccion;
import com.example.claseInyecSpring.model.Mascota;
import com.example.claseInyecSpring.model.Persona;
import com.example.claseInyecSpring.model.Proyecto;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface IpersonaService {

    List<Persona> obtenerTodos();

    Optional<Persona> obtenerPorId(Long id);

    Persona guardarPersona(Persona persona);

    Persona agregarMascota(Long personaId, Mascota mascota);

    Persona asignarDireccion(Long personaId, Direccion direccion);

    Persona asignarProyecto(Long personaId, Long proyectoId);
    Set<Proyecto> obtenerProyectosDePersona(Long personaId);

}