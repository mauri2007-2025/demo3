# Gestor de Tareas — Cola de Prioridad (Max-Heap) y Árbol AVL

Sistema de escritorio desarrollado en **Java (Swing)** para la gestión de tareas de productividad, integrando un **montículo binario máximo (Max-Heap)** para priorización urgente y un **árbol AVL** para indexación y búsqueda eficiente por identificador único (`O(log n)`). Para iniciar el programa simplemente hay que ejecutarlo en el IDE a traves de VentanaPrincipal (El proyecto lo realizamos en Intellij IDEA, por ende hicimos uso de JavaFx). 

## Estructura del Proyecto

```text
src/main/java/com/tareas/
├── modelo/
│   ├── Prioridad.java          # Enumeración con niveles BAJA(1), MEDIA(2) y ALTA(3)
│   └── Tarea.java              # Entidad Tarea (id, descripcion, prioridad, fechaVencimiento)
├── estructuras/
│   ├── MaxHeapTareas.java      # Cola de prioridad con inserción, extracción y eliminación por ID
│   ├── NodoAVL.java            # Nodo del árbol AVL con factor de altura
│   └── ArbolAVL.java           # Árbol binario balanceado con rotaciones LL, RR, LR y RL
├── servicio/
│   └── GestorTareas.java       # Capa coordinadora que mantiene sincronizados Heap y AVL
├── pruebas/
│   └── PruebasConsola.java     # Casos de prueba automatizados en consola
└── ui/
    └── VentanaPrincipal.java   # Interfaz gráfica en Java Swing

