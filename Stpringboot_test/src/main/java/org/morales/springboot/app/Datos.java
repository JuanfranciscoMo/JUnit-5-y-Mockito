package org.morales.springboot.app;

import org.morales.springboot.app.models.Banco;
import org.morales.springboot.app.models.Cuenta;

import java.math.BigDecimal;

public class Datos {

//    public static final Cuenta CUENTA_001 =
//            new Cuenta(new BigDecimal("1000"), "Andrés", 1L);
//
//    public static final Cuenta CUENTA_002 =
//            new Cuenta(new BigDecimal("2000"), "Jhon", 2L);
//
//    public static final Banco BANCO =
//            new Banco(1L, "El banco financiero", 0);




    public  static  Cuenta crearCuenta001() {
        return  new Cuenta(new BigDecimal("1000"), "Andrés", 1L);
    }

    public  static  Cuenta crearCuenta002() {
        return  new Cuenta(new BigDecimal("2000"), "Jhon", 2L);
    }

    public static Banco crearBanco() {
        return new Banco(1L, "El banco financiero", 0);
    }
}

