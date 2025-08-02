package com.ivanbarajastech.datagol.clases;

public class Equipo {
    private String nombre;
    private String urlLogo;

    public Equipo(String nombre, String urlLogo) {
        this.nombre = nombre;
        this.urlLogo = urlLogo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUrlLogo() {
        return urlLogo;
    }
}
