package com.tareas.estructuras;

import com.tareas.modelo.Tarea;
import java.util.ArrayList;
import java.util.List;

public class ArbolAVL {
    private NodoAVL raiz;

    public void insertar(Tarea tarea) {
        raiz = insertarRec(raiz, tarea);
    }

    private NodoAVL insertarRec(NodoAVL nodo, Tarea tarea) {
        if (nodo == null) {
            return new NodoAVL(tarea);
        }

        if (tarea.getId() < nodo.tarea.getId()) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, tarea);
        } else if (tarea.getId() > nodo.tarea.getId()) {
            nodo.derecho = insertarRec(nodo.derecho, tarea);
        } else {
            throw new IllegalArgumentException("Ya existe una tarea con el ID: " + tarea.getId());
        }

        actualizarAltura(nodo);
        return balancear(nodo);
    }

    public Tarea buscar(int id) {
        NodoAVL actual = raiz;
        while (actual != null) {
            if (id == actual.tarea.getId()) {
                return actual.tarea;
            } else if (id < actual.tarea.getId()) {
                actual = actual.izquierdo;
            } else {
                actual = actual.derecho;
            }
        }
        return null;
    }

    public void eliminar(int id) {
        raiz = eliminarRec(raiz, id);
    }

    private NodoAVL eliminarRec(NodoAVL nodo, int id) {
        if (nodo == null) {
            return null;
        }

        if (id < nodo.tarea.getId()) {
            nodo.izquierdo = eliminarRec(nodo.izquierdo, id);
        } else if (id > nodo.tarea.getId()) {
            nodo.derecho = eliminarRec(nodo.derecho, id);
        } else {
            if (nodo.izquierdo == null || nodo.derecho == null) {
                nodo = (nodo.izquierdo != null) ? nodo.izquierdo : nodo.derecho;
            } else {
                NodoAVL sucesor = obtenerMinimo(nodo.derecho);
                nodo.tarea = sucesor.tarea;
                nodo.derecho = eliminarRec(nodo.derecho, sucesor.tarea.getId());
            }
        }

        if (nodo == null) {
            return null;
        }

        actualizarAltura(nodo);
        return balancear(nodo);
    }

    public int obtenerAlturaTotal() {
        return altura(raiz);
    }

    public boolean estaBalanceado() {
        return verificarBalance(raiz);
    }

    private boolean verificarBalance(NodoAVL nodo) {
        if (nodo == null) return true;
        int fb = factorBalance(nodo);
        return Math.abs(fb) <= 1
                && verificarBalance(nodo.izquierdo)
                && verificarBalance(nodo.derecho);
    }

    public List<Tarea> recorridoInorden() {
        List<Tarea> resultado = new ArrayList<>();
        inordenRec(raiz, resultado);
        return resultado;
    }

    private void inordenRec(NodoAVL nodo, List<Tarea> lista) {
        if (nodo != null) {
            inordenRec(nodo.izquierdo, lista);
            lista.add(nodo.tarea);
            inordenRec(nodo.derecho, lista);
        }
    }

    private NodoAVL obtenerMinimo(NodoAVL nodo) {
        while (nodo.izquierdo != null) {
            nodo = nodo.izquierdo;
        }
        return nodo;
    }

    private int altura(NodoAVL nodo) {
        return (nodo == null) ? 0 : nodo.altura;
    }

    private void actualizarAltura(NodoAVL nodo) {
        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }

    private int factorBalance(NodoAVL nodo) {
        return (nodo == null) ? 0 : altura(nodo.izquierdo) - altura(nodo.derecho);
    }

    private NodoAVL balancear(NodoAVL nodo) {
        int fb = factorBalance(nodo);

        // Caso Izquierda-Izquierda (LL)
        if (fb > 1 && factorBalance(nodo.izquierdo) >= 0) {
            return rotarDerecha(nodo);
        }

        // Caso Izquierda-Derecha (LR)
        if (fb > 1 && factorBalance(nodo.izquierdo) < 0) {
            nodo.izquierdo = rotarIzquierda(nodo.izquierdo);
            return rotarDerecha(nodo);
        }

        // Caso Derecha-Derecha (RR)
        if (fb < -1 && factorBalance(nodo.derecho) <= 0) {
            return rotarIzquierda(nodo);
        }

        // Caso Derecha-Izquierda (RL)
        if (fb < -1 && factorBalance(nodo.derecho) > 0) {
            nodo.derecho = rotarDerecha(nodo.derecho);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    private NodoAVL rotarDerecha(NodoAVL y) {
        NodoAVL x = y.izquierdo;
        NodoAVL t2 = x.derecho;

        x.derecho = y;
        y.izquierdo = t2;

        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private NodoAVL rotarIzquierda(NodoAVL x) {
        NodoAVL y = x.derecho;
        NodoAVL t2 = y.izquierdo;

        y.izquierdo = x;
        x.derecho = t2;

        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }
}