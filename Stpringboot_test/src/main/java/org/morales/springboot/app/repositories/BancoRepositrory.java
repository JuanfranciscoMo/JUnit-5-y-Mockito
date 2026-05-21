package org.morales.springboot.app.repositories;

import org.morales.springboot.app.models.Banco;

import java.util.List;

public interface BancoRepositrory {
    List<Banco> findAll();
    Banco findById(Long id);
    void update(Banco banco);

}
