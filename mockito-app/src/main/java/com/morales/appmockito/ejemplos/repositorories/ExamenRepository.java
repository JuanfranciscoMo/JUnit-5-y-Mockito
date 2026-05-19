package com.morales.appmockito.ejemplos.repositorories;

import com.morales.appmockito.ejemplos.models.Examen;

import java.util.List;

public interface ExamenRepository {
    Examen guardar(Examen examen);
    List<Examen> finAll();
    void gardarVarias(List<String> preguntas);

}
