package com.morales.appmockito.ejemplos.repositorories;

import com.morales.appmockito.ejemplos.models.Examen;

import java.util.List;

public interface PreguntaRepository {
    List<String> findPreguntasPorExamenId(Long id);

    void gardarVarias(List<String> preguntas);
}
