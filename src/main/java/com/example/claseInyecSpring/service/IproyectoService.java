package com.example.claseInyecSpring.service;

import com.example.claseInyecSpring.model.Proyecto;

import java.util.List;

public interface IproyectoService {
    Proyecto guardarProyecto(Proyecto proyecto);

    List<Proyecto> obtenerTodos();
}