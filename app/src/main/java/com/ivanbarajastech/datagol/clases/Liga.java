package com.ivanbarajastech.datagol.clases;

public class Liga {
    private String nombre;
    private int imagenResId;
    private int idPais;



    public Liga(String nombre, int imagenResId, int idPais) {
        this.nombre = nombre;
        this.imagenResId = imagenResId;
        this.idPais = idPais;
    }

    public int getIdPais() {
        return idPais;
    }

    public String getNombre() {
        return nombre;
    }

    public int getImagenResId() {
        return imagenResId;
    }
}
