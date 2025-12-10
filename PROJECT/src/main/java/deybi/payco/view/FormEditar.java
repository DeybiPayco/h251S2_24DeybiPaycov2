package main.java.deybi.payco.view;

import main.java.deybi.payco.controller.ComputadoraController;
import main.java.deybi.payco.model.Computadora;

import javax.swing.*;
import java.awt.*;

public class FormEditar extends JDialog {

    private JTextField txtId, txtCodigo, txtMarca, txtModelo, txtRam, txtAlmacenamiento, txtFechaMantenimiento, txtFechaRegistro;
    private JComboBox<String> cbTipo, cbSO;
    private JRadioButton rbActivo, rbInactivo;
    private JButton btnActualizar, btnCancelar;
    private ComputadoraController controller;
    private JFrame parent;
    private Computadora computadora;

    public FormEditar(JFrame parent, ComputadoraController controller, Computadora comp) {
        super(parent, "Editar Computadora", true);
        this.parent = parent;
        this.controller = controller;
        this.computadora = comp;
        setSize(420, 420);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(11,2,6,6));

        txtId = new JTextField(String.valueOf(comp.getId()));
        txtId.setEditable(false);
        txtCodigo = new JTextField(comp.getCodigo());
        cbTipo = new JComboBox<>(new String[]{"Laptop","PC Escritorio","All-in-One"});
        cbTipo.setSelectedItem(comp.getTipoEquipo());
        txtMarca = new JTextField(comp.getMarca());
        txtModelo = new JTextField(comp.getModelo());
        cbSO = new JComboBox<>(new String[]{"Windows 10","Windows 11","Linux","macOS"});
        cbSO.setSelectedItem(comp.getSistemaOperativo());
        txtRam = new JTextField(comp.getRam());
        txtAlmacenamiento = new JTextField(String.valueOf(comp.getAlmacenamiento()));
        txtFechaMantenimiento = new JTextField(comp.getFechaMantenimiento());
        txtFechaRegistro = new JTextField(comp.getFechaRegistro());

        rbActivo = new JRadioButton("Activo");
        rbInactivo = new JRadioButton("Inactivo");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbActivo);
        bg.add(rbInactivo);
        if ("Activo".equalsIgnoreCase(comp.getEstado())) rbActivo.setSelected(true);
        else rbInactivo.setSelected(true);

        btnActualizar = new JButton("Actualizar");
        btnCancelar = new JButton("Cancelar");

        add(new JLabel("ID:")); add(txtId);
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

        add(btnActualizar); add(btnCancelar);

        btnActualizar.addActionListener(e -> actualizar());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void actualizar() {
        try {
            computadora.setCodigo(txtCodigo.getText());
            computadora.setTipoEquipo(cbTipo.getSelectedItem().toString());
            computadora.setMarca(txtMarca.getText());
            computadora.setModelo(txtModelo.getText());
            computadora.setSistemaOperativo(cbSO.getSelectedItem().toString());
            computadora.setRam(txtRam.getText());
            computadora.setAlmacenamiento(Integer.parseInt(txtAlmacenamiento.getText()));
            computadora.setFechaMantenimiento(txtFechaMantenimiento.getText());
            computadora.setFechaRegistro(txtFechaRegistro.getText());
            computadora.setEstado(rbActivo.isSelected() ? "Activo" : "Inactivo");

            boolean ok = controller.actualizar(computadora);
            if (ok) {
                JOptionPane.showMessageDialog(this, "Actualizado correctamente");
                ((MainView) parent).cargarTabla();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Error al actualizar");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Revisa los datos: " + ex.getMessage());
        }
    }
}
