package com.cynthia.aplicacionweb.manejosesiones.models;

public class LoginCounter {
    private int contador;

    public LoginCounter() {
        this.contador = 0;
    }

    public LoginCounter(int contador) {
        this.contador = contador;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public void incrementar() {
        this.contador++;
    }
}
