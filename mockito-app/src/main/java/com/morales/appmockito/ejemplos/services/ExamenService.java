package com.morales.appmockito.ejemplos.services;

import com.morales.appmockito.ejemplos.models.Examen;

import java.util.List;
import java.util.Optional;

public interface ExamenService {
    Optional <Examen> findExamenPorNombre(String nombre);
    Examen findExamenPorNombreConPreguntas(String nombre);
    Examen guardar(Examen examen);
}
