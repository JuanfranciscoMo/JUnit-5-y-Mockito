package org.morales.junit5app.ejemplos.execptions;

public class DineroInsuficioenteExcption extends  RuntimeException{
    public DineroInsuficioenteExcption(String message) {
        super(message);
    }
}
