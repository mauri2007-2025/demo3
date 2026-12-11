package com.tareas.estructuras;

import com.tareas.modelo.Tarea;
import java.util.ArrayList;
import java.util.List;

public class MaxHeapTareas {
    private final List<Tarea> heap;

    public MaxHeapTareas() {
        this.heap = new ArrayList<>();
    }

    public boolean estaVacio() {
        return heap.isEmpty();
    }

    public int tamano() {
        return heap.size();
    }

    public Tarea verMasPrioritaria() {
        return heap.isEmpty() ? null : heap.get(0);
    }

    public void insertar(Tarea tarea) {
        heap.add(tarea);
        subir(heap.size() - 1);
    }

    public Tarea extraerMax() {
        if (heap.isEmpty()) return null;

        Tarea max = heap.get(0);
        Tarea ultima = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, ultima);
            bajar(0);
        }
        return max;
    }

    public boolean eliminarPorId(int id) {
        int indice = -1;
        for (int i = 0; i < heap.size(); i++) {
            if (heap.get(i).getId() == id) {
                indice = i;
                break;
            }
        }
        if (indice == -1) return false;

        int ultimoIndice = heap.size() - 1;
        if (indice == ultimoIndice) {
            heap.remove(ultimoIndice);
            return true;
        }

        Tarea reemplazo = heap.remove(ultimoIndice);
        heap.set(indice, reemplazo);

        int padre = (indice - 1) / 2;
        if (indice > 0 && tieneMayorPrioridad(heap.get(indice), heap.get(padre))) {
            subir(indice);
        } else {
            bajar(indice);
        }
        return true;
    }

    public List<Tarea> obtenerCopiaElementos() {
        return new ArrayList<>(heap);
    }

    private void subir(int indice) {
        while (indice > 0) {
            int padre = (indice - 1) / 2;
            if (tieneMayorPrioridad(heap.get(indice), heap.get(padre))) {
                intercambiar(indice, padre);
                indice = padre;
            } else {
                break;
            }
        }
    }

    private void bajar(int indice) {
        int n = heap.size();
        while (true) {
            int mayor = indice;
            int izq = 2 * indice + 1;
            int der = 2 * indice + 2;

            if (izq < n && tieneMayorPrioridad(heap.get(izq), heap.get(mayor))) {
                mayor = izq;
            }
            if (der < n && tieneMayorPrioridad(heap.get(der), heap.get(mayor))) {
                mayor = der;
            }

            if (mayor != indice) {
                intercambiar(indice, mayor);
                indice = mayor;
            } else {
                break;
            }
        }
    }

    private boolean tieneMayorPrioridad(Tarea a, Tarea b) {
        int compPrioridad = Integer.compare(a.getPrioridad().getValor(), b.getPrioridad().getValor());
        if (compPrioridad != 0) {
            return compPrioridad > 0;
        }
        return a.getFechaVencimiento().isBefore(b.getFechaVencimiento());
    }

    private void intercambiar(int i, int j) {
        Tarea temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
}