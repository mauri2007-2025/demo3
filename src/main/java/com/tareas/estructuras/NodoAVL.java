package com.tareas.estructuras;

import com.tareas.modelo.Tarea;

public class NodoAVL {
    public Tarea tarea;
    public int altura;
    public NodoAVL izquierdo;
    public NodoAVL derecho;

    public NodoAVL(Tarea tarea) {
        this.tarea = tarea;
        this.altura = 1;
    }
}