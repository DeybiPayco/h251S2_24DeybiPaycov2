package main.java.deybi.payco.view;

import main.java.deybi.payco.controller.ComputadoraController;
import main.java.deybi.payco.model.Computadora;

import javax.swing.*;
import java.awt.*;

public class FormAgregar extends JDialog {

    private JTextField txtCodigo, txtMarca, txtModelo, txtRam, txtAlmacenamiento, txtFechaMantenimiento, txtFechaRegistro;
    private JComboBox<String> cbTipo, cbSO;
    private JRadioButton rbActivo, rbInactivo;
    private JButton btnGuardar, btnCancelar;
    private ComputadoraController controller;
    private JFrame parent;

    public FormAgregar(JFrame parent, ComputadoraController controller) {
        super(parent, "Agregar Computadora", true);
        this.parent = parent;
        this.controller = controller;
        setSize(420, 420);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(11,2,6,6));

        txtCodigo = new JTextField();
        cbTipo = new JComboBox<>(new String[]{"Laptop","PC Escritorio","All-in-One"});
        txtMarca = new JTextField();
        txtModelo = new JTextField();
        cbSO = new JComboBox<>(new String[]{"Windows 10","Windows 11","Linux","macOS"});
        txtRam = new JTextField();
        txtAlmacenamiento = new JTextField();
        txtFechaMantenimiento = new JTextField();
        txtFechaRegistro = new JTextField();

        rbActivo = new JRadioButton("Activo");
        rbInactivo = new JRadioButton("Inactivo");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbActivo);
        bg.add(rbInactivo);
        rbActivo.setSelected(true);

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        add(new JLabel("Código:")); add(txtCodigo);
        add(new JLabel("Tipo de equipo:")); add(cbTipo);
        add(new JLabel("Marca:")); add(txtMarca);
        add(new JLabel("Modelo:")); add(txtModelo);
        add(new JLabel("Sistema operativo:")); add(cbSO);
        add(new JLabel("RAM (ej: 8GB):")); add(txtRam);
        add(new JLabel("Almacenamiento (GB):")); add(txtAlmacenamiento);
        add(new JLabel("Fecha mantenimiento (YYYY-MM-DD):")); add(txtFechaMantenimiento);
        add(new JLabel("Fecha registro (YYYY-MM-DD):")); add(txtFechaRegistro);
        add(new JLabel("Estado:"));

        JPanel pEstado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        pEstado.add(rbActivo); pEstado.add(rbInactivo);
        add(pEstado);

        add(btnGuardar); add(btnCancelar);

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardar() {
        try {
            Computadora c = new Computadora();
            c.setCodigo(txtCodigo.getText());
            c.setTipoEquipo(cbTipo.getSelectedItem().toString());
            c.setMarca(txtMarca.getText());
            c.setModelo(txtModelo.getText());
            c.setSistemaOperativo(cbSO.getSelectedItem().toString());
            c.setRam(txtRam.getText());
            c.setAlmacenamiento(Integer.parseInt(txtAlmacenamiento.getText()));
            c.setFechaMantenimiento(txtFechaMantenimiento.getText());
            c.setFechaRegistro(txtFechaRegistro.getText());
            c.setEstado(rbActivo.isSelected() ? "Activo" : "Inactivo");

            boolean ok = controller.agregar(c);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Guardado correctamente");
                ((MainView) parent).cargarTabla();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Revisa los datos: " + ex.getMessage());
        }
    }
}
