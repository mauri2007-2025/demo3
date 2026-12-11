package com.tareas.servicio;

import com.tareas.estructuras.ArbolAVL;
import com.tareas.estructuras.MaxHeapTareas;
import com.tareas.modelo.Tarea;
import java.util.List;

public class GestorTareas {
    private final MaxHeapTareas heapPrioridad;
    private final ArbolAVL indiceAVL;

    public GestorTareas() {
        this.heapPrioridad = new MaxHeapTareas();
        this.indiceAVL = new ArbolAVL();
    }

    public void agregarTarea(Tarea tarea) {
        if (indiceAVL.buscar(tarea.getId()) != null) {
            throw new IllegalArgumentException("El ID " + tarea.getId() + " ya está registrado.");
        }
        indiceAVL.insertar(tarea);
        heapPrioridad.insertar(tarea);
    }

    public Tarea obtenerMasPrioritaria() {
        return heapPrioridad.verMasPrioritaria();
    }

    public Tarea completarMasPrioritaria() {
        Tarea urgente = heapPrioridad.extraerMax();
        if (urgente != null) {
            indiceAVL.eliminar(urgente.getId());
        }
        return urgente;
    }

    public boolean completarTareaPorId(int id) {
        Tarea encontrada = indiceAVL.buscar(id);
        if (encontrada == null) {
            return false;
        }
        indiceAVL.eliminar(id);
        heapPrioridad.eliminarPorId(id);
        return true;
    }

    public Tarea buscarPorId(int id) {
        return indiceAVL.buscar(id);
    }

    public List<Tarea> listarOrdenadasPorId() {
        return indiceAVL.recorridoInorden();
    }

    public List<Tarea> obtenerEstadoHeap() {
        return heapPrioridad.obtenerCopiaElementos();
    }

    public int obtenerAlturaAVL() {
        return indiceAVL.obtenerAlturaTotal();
    }

    public boolean verificarBalanceAVL() {
        return indiceAVL.estaBalanceado();
    }
}