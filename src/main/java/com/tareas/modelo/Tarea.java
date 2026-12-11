package com.tareas.modelo;

import java.time.LocalDate;
import java.util.Objects;

public class Tarea {
    private final int id;
    private String descripcion;
    private Prioridad prioridad;
    private LocalDate fechaVencimiento;

    public Tarea(int id, String descripcion, Prioridad prioridad, LocalDate fechaVencimiento) {
        this.id = id;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.fechaVencimiento = fechaVencimiento;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tarea)) return false;
        Tarea otra = (Tarea) o;
        return id == otra.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[ID: %d] %s | Prioridad: %s | Vence: %s",
                id, descripcion, prioridad, fechaVencimiento);
    }
}