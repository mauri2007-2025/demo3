package com.tareas.pruebas;

import com.tareas.modelo.Prioridad;
import com.tareas.modelo.Tarea;
import com.tareas.servicio.GestorTareas;

import java.time.LocalDate;

public class PruebaConsola {
    public static void main(String[] args) {
        System.out.println("=== 1. PRUEBA DE INSERCIÓN Y PRIORIDAD (EJEMPLO DEL ENUNCIADO) ===");
        GestorTareas gestor = new GestorTareas();
        gestor.agregarTarea(new Tarea(101, "Estudiar para el examen", Prioridad.ALTA, LocalDate.of(2026, 12, 12)));
        gestor.agregarTarea(new Tarea(102, "Comprar útiles escolares", Prioridad.MEDIA, LocalDate.of(2026, 12, 15)));
        gestor.agregarTarea(new Tarea(103, "Revisar correos electrónicos", Prioridad.BAJA, LocalDate.of(2026, 12, 18)));

        System.out.println("Más prioritaria actual: " + gestor.obtenerMasPrioritaria());
        System.out.println("Recorrido AVL inorden (ordenado por ID): " + gestor.listarOrdenadasPorId());

        System.out.println("\n=== 2. PRUEBA DE INDEXACIÓN Y BÚSQUEDA POR ID EN AVL ===");
        Tarea buscada = gestor.buscarPorId(102);
        System.out.println("Buscar ID 102 -> " + (buscada != null ? buscada : "No encontrada"));
        System.out.println("Buscar ID 999 -> " + (gestor.buscarPorId(999) != null ? "Encontrada" : "No encontrada"));

        System.out.println("\n=== 3. PRUEBA DE ELIMINACIÓN Y EXTRACCIÓN ===");
        System.out.println("Completando más urgente: " + gestor.completarMasPrioritaria());
        System.out.println("Siguiente más urgente: " + gestor.obtenerMasPrioritaria());
        System.out.println("ID 101 tras completarse en AVL: " + gestor.buscarPorId(101));

        boolean elim103 = gestor.completarTareaPorId(103);
        System.out.println("Eliminar tarea específica ID 103: " + elim103);
        System.out.println("Tareas restantes en AVL: " + gestor.listarOrdenadasPorId());

        System.out.println("\n=== 4. PRUEBA DE EQUILIBRIO AVL CON SECUENCIA ASCENDENTE ===");
        GestorTareas gestorBalance = new GestorTareas();
        for (int id = 1; id <= 7; id++) {
            gestorBalance.agregarTarea(new Tarea(id, "Tarea #" + id, Prioridad.MEDIA, LocalDate.of(2026, 12, 20)));
        }
        System.out.println("Insertados IDs 1..7 -> Altura AVL: " + gestorBalance.obtenerAlturaAVL()
                + " | Balanceado: " + gestorBalance.verificarBalanceAVL());
        System.out.println("Inorden tras balanceo: " + gestorBalance.listarOrdenadasPorId());
    }
}