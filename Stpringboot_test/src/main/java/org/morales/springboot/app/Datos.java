package org.morales.springboot.app;

import org.morales.springboot.app.models.Banco;
import org.morales.springboot.app.models.Cuenta;

import java.math.BigDecimal;
import java.util.Optional;

public class Datos {

//    public static final Cuenta CUENTA_001 =
//            new Cuenta(new BigDecimal("1000"), "Andrés", 1L);
//
//    public static final Cuenta CUENTA_002 =
//            new Cuenta(new BigDecimal("2000"), "Jhon", 2L);
//
//    public static final Banco BANCO =
//            new Banco(1L, "El banco financiero", 0);




    public  static Optional<Cuenta> crearCuenta001() {
        return Optional.of(new Cuenta(new BigDecimal("1000"), "Andrés", 1L));
    }

    public  static  Optional<Cuenta> crearCuenta002() {
        return  Optional.of(new Cuenta(new BigDecimal("2000"), "Jhon", 2L));
    }

    public static Optional<Banco> crearBanco() {
        return Optional.of(new Banco(1L, "El banco financiero", 0));
    }
}

