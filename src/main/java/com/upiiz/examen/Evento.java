package com.upiiz.examen;

import java.time.LocalDate;

public class Evento {
    private int id;
    private String nombre;
    private String lugar;
    private LocalDate fecha;
    private int capacidad;

    // Constructor vacío (necesario para Thymeleaf)
    public Evento() {}

    // Constructor con datos (para los 10 ejemplos)
    public Evento(int id, String nombre, String lugar, LocalDate fecha, int capacidad) {
        this.id = id;
        this.nombre = nombre;
        this.lugar = lugar;
        this.fecha = fecha;
        this.capacidad = capacidad;
    }

    // GETTERS Y SETTERS
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getLugar() { return lugar; }
    public void setLugar(String lugar) { this.lugar = lugar; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
}