package org.morales.springboot.app.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.*;

@Entity
@Table(name = "bancos")
public class Banco {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(name = "total_transferecias")
    private int totalTransferecnia;

    public Banco() {
    }

    public Banco(Long id, String nombre, int totalTransferecnia) {
        this.id = id;
        this.nombre = nombre;
        this.totalTransferecnia = totalTransferecnia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getTotalTransferecnia() {
        return totalTransferecnia;
    }

    public void setTotalTransferecnia(int totalTransferecnia) {
        this.totalTransferecnia = totalTransferecnia;
    }


}
