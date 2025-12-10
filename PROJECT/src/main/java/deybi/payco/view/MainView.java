package main.java.deybi.payco.view;

import main.java.deybi.payco.controller.ComputadoraController;
import main.java.deybi.payco.model.Computadora;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MainView extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnNuevo, btnEditar, btnEliminar, btnActualizar;

    private ComputadoraController controller;

    public MainView(ComputadoraController controller) {

        this.controller = controller;

        setTitle("Gestión de Computadoras");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // PANEL DE BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout());
        btnNuevo = new JButton("Nuevo");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnActualizar = new JButton("Actualizar");

        panelBotones.add(btnNuevo);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnActualizar);

        add(panelBotones, BorderLayout.NORTH);

        // TABLA con los 10 campos
        modelo = new DefaultTableModel(new String[]{
                "ID",
                "Código",
                "Tipo",
                "Marca",
                "Modelo",
                "Sistema Operativo",
                "RAM",
                "Almacenamiento (GB)",
                "Fecha Mantenimiento",
                "Fecha Registro",
                "Estado"
        }, 0);

        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        cargarTabla();

        // EVENTOS
        btnNuevo.addActionListener(e -> new FormAgregar(this, controller).setVisible(true));

        btnEditar.addActionListener(e -> abrirFormEditar());

        btnEliminar.addActionListener(e -> eliminar());

        btnActualizar.addActionListener(e -> cargarTabla());
    }

    // ========= CARGAR DATOS EN TABLA =========
    public void cargarTabla() {

        modelo.setRowCount(0);

        List<Computadora> lista = controller.listar();

        for (Computadora c : lista) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getCodigo(),
                    c.getTipoEquipo(),
                    c.getMarca(),
                    c.getModelo(),
                    c.getSistemaOperativo(),
                    c.getRam(),
                    c.getAlmacenamiento(),
                    c.getFechaMantenimiento(),
                    c.getFechaRegistro(),
                    c.getEstado()
            });
        }
    }

    // ========= EDITAR =========
    private void abrirFormEditar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila para editar");
            return;
        }

        Computadora c = new Computadora(
                (int) modelo.getValueAt(fila, 0),
                modelo.getValueAt(fila, 1).toString(),
                modelo.getValueAt(fila, 2).toString(),
                modelo.getValueAt(fila, 3).toString(),
                modelo.getValueAt(fila, 4).toString(),
                modelo.getValueAt(fila, 5).toString(),
                modelo.getValueAt(fila, 6).toString(),
                Integer.parseInt(modelo.getValueAt(fila, 7).toString()),
                modelo.getValueAt(fila, 8).toString(),
                modelo.getValueAt(fila, 9).toString(),
                modelo.getValueAt(fila, 10).toString()
        );

        new FormEditar(this, controller, c).setVisible(true);
    }

    // ========= ELIMINAR =========
    private void eliminar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Seleccione una fila para eliminar");
            return;
        }

        int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar este registro?",
                "Confirmación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            if (controller.eliminar(id)) {
                JOptionPane.showMessageDialog(this, "Eliminado correctamente");
                cargarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar");
            }
        }
    }
}
