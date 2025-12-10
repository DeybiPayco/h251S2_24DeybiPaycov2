package main.java.deybi.payco.controller;

import main.java.deybi.payco.database.Conexion;
import main.java.deybi.payco.model.Computadora;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ComputadoraDAO {

    public List<Computadora> listar() {
        List<Computadora> lista = new ArrayList<>();
        String sql = "SELECT id, codigo, tipo_equipo, marca, modelo, sistema_operativo, ram, almacenamiento, fecha_mantenimiento, fecha_registro, estado FROM computadoras";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Computadora c = new Computadora(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("tipo_equipo"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("sistema_operativo"),
                        rs.getString("ram"),
                        rs.getInt("almacenamiento"),
                        rs.getString("fecha_mantenimiento"),
                        rs.getString("fecha_registro"),
                        rs.getString("estado")
                );
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Error listando: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    public boolean agregar(Computadora c) {
        String sql = "INSERT INTO computadoras (codigo, tipo_equipo, marca, modelo, sistema_operativo, ram, almacenamiento, fecha_mantenimiento, fecha_registro, estado) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getTipoEquipo());
            ps.setString(3, c.getMarca());
            ps.setString(4, c.getModelo());
            ps.setString(5, c.getSistemaOperativo());
            ps.setString(6, c.getRam());
            ps.setInt(7, c.getAlmacenamiento());
            ps.setString(8, c.getFechaMantenimiento());
            ps.setString(9, c.getFechaRegistro());
            ps.setString(10, c.getEstado());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error agregando: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean actualizar(Computadora c) {
        String sql = "UPDATE computadoras SET codigo=?, tipo_equipo=?, marca=?, modelo=?, sistema_operativo=?, ram=?, almacenamiento=?, fecha_mantenimiento=?, fecha_registro=?, estado=? WHERE id=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getCodigo());
            ps.setString(2, c.getTipoEquipo());
            ps.setString(3, c.getMarca());
            ps.setString(4, c.getModelo());
            ps.setString(5, c.getSistemaOperativo());
            ps.setString(6, c.getRam());
            ps.setInt(7, c.getAlmacenamiento());
            ps.setString(8, c.getFechaMantenimiento());
            ps.setString(9, c.getFechaRegistro());
            ps.setString(10, c.getEstado());
            ps.setInt(11, c.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error actualizando: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM computadoras WHERE id=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Error eliminando: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
