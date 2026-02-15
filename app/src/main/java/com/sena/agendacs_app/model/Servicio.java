package com.sena.agendacs_app.model;

public class Servicio {
    private String cliente;
    private String zona;
    private String tecnico;
    private String descripcion;

    // Constructor vacío
    public Servicio() {}

    // Constructor con parámetros
    public Servicio(String cliente, String zona, String tecnico, String descripcion) {
        this.cliente = cliente;
        this.zona = zona;
        this.tecnico = tecnico;
        this.descripcion = descripcion;
    }

    // Getters y Setters (POO)
    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public String getZona() { return zona; }
    public void setZona(String zona) { this.zona = zona; }

    public String getTecnico() { return tecnico; }
    public void setTecnico(String tecnico) { this.tecnico = tecnico; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
