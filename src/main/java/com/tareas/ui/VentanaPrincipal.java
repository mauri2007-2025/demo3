package com.tareas.ui;

import com.tareas.modelo.Prioridad;
import com.tareas.modelo.Tarea;
import com.tareas.servicio.GestorTareas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class VentanaPrincipal extends JFrame {
    private final GestorTareas gestor;

    private final JTextField txtId;
    private final JTextField txtDescripcion;
    private final JComboBox<Prioridad> cmbPrioridad;
    private final JTextField txtFecha;
    private final JTextField txtBuscarId;

    private final JLabel lblMasUrgente;
    private final JLabel lblEstadoAvl;

    private final DefaultTableModel modeloTablaHeap;
    private final DefaultTableModel modeloTablaAvl;
    private final JTable tablaHeap;
    private final JTable tablaAvl;
    private final JTextArea areaLog;

    public VentanaPrincipal() {
        this.gestor = new GestorTareas();

        setTitle("Gestor de Tareas - Heap + Árbol AVL");
        setSize(980, 640);
        setMinimumSize(new Dimension(920, 580));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        txtId = new JTextField(6);
        txtDescripcion = new JTextField(16);
        cmbPrioridad = new JComboBox<>(new Prioridad[]{
                Prioridad.ALTA, Prioridad.MEDIA, Prioridad.BAJA
        });
        txtFecha = new JTextField(LocalDate.now().toString(), 10);
        txtBuscarId = new JTextField(8);

        lblMasUrgente = new JLabel("Tarea más urgente: Ninguna");
        lblEstadoAvl = new JLabel("AVL -> Altura: 0 | Balanceado: Sí");

        String[] columnas = {"ID", "Descripción", "Prioridad", "Vencimiento"};
        modeloTablaHeap = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTablaAvl = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaHeap = new JTable(modeloTablaHeap);
        tablaAvl = new JTable(modeloTablaAvl);

        areaLog = new JTextArea(6, 40);
        areaLog.setEditable(false);
        areaLog.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        construirInterfaz();
        refrescarVista();
    }

    private void construirInterfaz() {
        JPanel panelNorte = new JPanel();
        panelNorte.setLayout(new BoxLayout(panelNorte, BoxLayout.Y_AXIS));
        panelNorte.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        JPanel panelAgregar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelAgregar.setBorder(BorderFactory.createTitledBorder("Nueva tarea"));
        panelAgregar.add(new JLabel("ID:"));
        panelAgregar.add(txtId);
        panelAgregar.add(new JLabel("Descripción:"));
        panelAgregar.add(txtDescripcion);
        panelAgregar.add(new JLabel("Prioridad:"));
        panelAgregar.add(cmbPrioridad);
        panelAgregar.add(new JLabel("Fecha (YYYY-MM-DD):"));
        panelAgregar.add(txtFecha);

        JButton btnAgregar = new JButton("Agregar");
        btnAgregar.addActionListener(e -> agregarTarea());
        panelAgregar.add(btnAgregar);

        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        panelBuscar.setBorder(BorderFactory.createTitledBorder("Buscar en Árbol AVL por ID"));
        panelBuscar.add(new JLabel("ID a buscar:"));
        panelBuscar.add(txtBuscarId);

        JButton btnBuscar = new JButton("Buscar ID");
        btnBuscar.addActionListener(e -> buscarTareaPorId());
        panelBuscar.add(btnBuscar);

        JButton btnEliminarId = new JButton("Eliminar / Completar ID");
        btnEliminarId.addActionListener(e -> eliminarTareaPorId());
        panelBuscar.add(btnEliminarId);

        panelNorte.add(panelAgregar);
        panelNorte.add(Box.createVerticalStrut(5));
        panelNorte.add(panelBuscar);

        JPanel panelCentro = new JPanel(new BorderLayout(5, 5));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JPanel panelResumen = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 4));
        lblMasUrgente.setFont(lblMasUrgente.getFont().deriveFont(Font.BOLD));
        panelResumen.add(lblMasUrgente);
        panelResumen.add(new JLabel("|"));
        panelResumen.add(lblEstadoAvl);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Cola de Prioridad (Heap)", new JScrollPane(tablaHeap));
        pestanas.addTab("Índice por ID (AVL Inorden)", new JScrollPane(tablaAvl));

        panelCentro.add(panelResumen, BorderLayout.NORTH);
        panelCentro.add(pestanas, BorderLayout.CENTER);

        JPanel panelSur = new JPanel(new BorderLayout(5, 5));
        panelSur.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        JButton btnCompletarUrgente = new JButton("Completar tarea más urgente");
        btnCompletarUrgente.addActionListener(e -> completarMasUrgente());
        panelAcciones.add(btnCompletarUrgente);

        JButton btnLimpiarLog = new JButton("Limpiar registro");
        btnLimpiarLog.addActionListener(e -> areaLog.setText(""));
        panelAcciones.add(btnLimpiarLog);

        JScrollPane scrollLog = new JScrollPane(areaLog);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Registro de operaciones"));

        panelSur.add(panelAcciones, BorderLayout.NORTH);
        panelSur.add(scrollLog, BorderLayout.CENTER);

        add(panelNorte, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);
    }

    private void agregarTarea() {
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            String descripcion = txtDescripcion.getText().trim();
            if (descripcion.isEmpty()) {
                mostrarError("La descripción no puede estar vacía.");
                return;
            }
            Prioridad prioridad = (Prioridad) cmbPrioridad.getSelectedItem();
            LocalDate fecha = LocalDate.parse(txtFecha.getText().trim());

            Tarea nueva = new Tarea(id, descripcion, prioridad, fecha);
            gestor.agregarTarea(nueva);

            log("AGREGADA -> " + nueva);
            txtId.setText("");
            txtDescripcion.setText("");
            txtId.requestFocusInWindow();
            refrescarVista();
        } catch (NumberFormatException ex) {
            mostrarError("El ID debe ser un número entero válido.");
        } catch (DateTimeParseException ex) {
            mostrarError("La fecha debe tener el formato YYYY-MM-DD (ej. 2026-12-15).");
        } catch (IllegalArgumentException ex) {
            mostrarError(ex.getMessage());
        }
    }

    private void completarMasUrgente() {
        Tarea completada = gestor.completarMasPrioritaria();
        if (completada == null) {
            mostrarError("No hay tareas pendientes en la cola de prioridad.");
            return;
        }
        log("COMPLETADA (MAX HEAP + AVL) -> " + completada);
        refrescarVista();
    }

    private void buscarTareaPorId() {
        try {
            int id = Integer.parseInt(txtBuscarId.getText().trim());
            Tarea encontrada = gestor.buscarPorId(id);
            if (encontrada != null) {
                log("BUSCAR ID " + id + " (AVL) -> Encontrada: " + encontrada);
                JOptionPane.showMessageDialog(this,
                        "Tarea encontrada:\n" + encontrada,
                        "Búsqueda en AVL",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                log("BUSCAR ID " + id + " (AVL) -> No encontrada.");
                JOptionPane.showMessageDialog(this,
                        "No existe ninguna tarea con el ID " + id + ".",
                        "Búsqueda en AVL",
                        JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            mostrarError("Ingresa un ID numérico válido para buscar.");
        }
    }

    private void eliminarTareaPorId() {
        Integer id = obtenerIdParaEliminar();
        if (id == null) {
            return;
        }

        boolean eliminada = gestor.completarTareaPorId(id);
        if (eliminada) {
            log("ELIMINADA ID " + id + " (HEAP + AVL)");
            refrescarVista();
        } else {
            mostrarError("No se encontró ninguna tarea con el ID " + id + ".");
        }
    }

    private Integer obtenerIdParaEliminar() {
        String textoBuscar = txtBuscarId.getText().trim();
        if (!textoBuscar.isEmpty()) {
            try {
                return Integer.parseInt(textoBuscar);
            } catch (NumberFormatException ex) {
                mostrarError("El ID en el campo de búsqueda no es válido.");
                return null;
            }
        }

        int filaHeap = tablaHeap.getSelectedRow();
        if (filaHeap != -1) {
            return (Integer) modeloTablaHeap.getValueAt(filaHeap, 0);
        }

        int filaAvl = tablaAvl.getSelectedRow();
        if (filaAvl != -1) {
            return (Integer) modeloTablaAvl.getValueAt(filaAvl, 0);
        }

        mostrarError("Escribe un ID en 'ID a buscar' o selecciona una fila en la tabla.");
        return null;
    }

    private void refrescarVista() {
        Tarea urgente = gestor.obtenerMasPrioritaria();
        lblMasUrgente.setText("Tarea más urgente: " + (urgente != null ? urgente.toString() : "Ninguna"));

        String balanceTexto = gestor.verificarBalanceAVL() ? "Sí" : "No";
        lblEstadoAvl.setText(String.format("AVL -> Altura: %d | Balanceado: %s",
                gestor.obtenerAlturaAVL(), balanceTexto));

        cargarTabla(modeloTablaHeap, gestor.obtenerEstadoHeap());
        cargarTabla(modeloTablaAvl, gestor.listarOrdenadasPorId());
    }

    private void cargarTabla(DefaultTableModel modelo, List<Tarea> tareas) {
        modelo.setRowCount(0);
        for (Tarea t : tareas) {
            modelo.addRow(new Object[]{
                    t.getId(),
                    t.getDescripcion(),
                    t.getPrioridad(),
                    t.getFechaVencimiento()
            });
        }
    }

    private void log(String mensaje) {
        areaLog.append(mensaje + "\n");
        areaLog.setCaretPosition(areaLog.getDocument().getLength());
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}