package com.ivanbarajastech.datagol.clases;

public class Partido {
    private String equipoLocal;
    private String equipoVisitante;
    private String fecha;
    private int golesLocal;
    private int jornada;
    private int golesVisitante;
    private int imagenLocalResId;      // ID del drawable del equipo local
    private int imagenVisitanteResId;  // ID del drawable del equipo visitante

    public Partido(String equipoLocal, String equipoVisitante, String fecha, int golesLocal, int golesVisitante,
                   int imagenLocalResId, int imagenVisitanteResId) {
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.fecha = fecha;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
        this.imagenLocalResId = imagenLocalResId;
        this.imagenVisitanteResId = imagenVisitanteResId;
    }

    // getters
    public String getEquipoLocal() { return equipoLocal; }
    public String getEquipoVisitante() { return equipoVisitante; }
    public String getFecha() { return fecha; }
    public int getGolesLocal() { return golesLocal; }
    public int getGolesVisitante() { return golesVisitante; }
    public int getImagenLocalResId() { return imagenLocalResId; }
    public int getImagenVisitanteResId() { return imagenVisitanteResId; }
}

