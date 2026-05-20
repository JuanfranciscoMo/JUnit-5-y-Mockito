package com.morales.appmockito.ejemplos.repositorories;

import com.morales.appmockito.ejemplos.Datos;

import java.util.List;

public class PreguntaRepositoryImpl implements PreguntaRepository {
    @Override
    public List<String> findPreguntasPorExamenId(Long id) {
        System.out.println("PreguntaRepositorioImpl.findPreguntasPorExamenId");
        return Datos.PREGUNTAS;
    }

    @Override
    public void gardarVarias(List<String> preguntas) {
        System.out.println("PreguntaRepositorioImpl.gardarVarias");
    }
}
