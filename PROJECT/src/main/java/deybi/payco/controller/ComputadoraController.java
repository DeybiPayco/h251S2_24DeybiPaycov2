package main.java.deybi.payco.controller;

import main.java.deybi.payco.model.Computadora;

import java.util.List;

public class ComputadoraController {

    private ComputadoraDAO dao = new ComputadoraDAO();

    public List<Computadora> listar() {
        return dao.listar();
    }

    public boolean agregar(Computadora c) {
        return dao.agregar(c);
    }

    public boolean actualizar(Computadora c) {
        return dao.actualizar(c);
    }

    public boolean eliminar(int id) {
        return dao.eliminar(id);
    }
}
