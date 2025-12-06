package service;

import database.Conexion;
import model.Equipo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAO {

    public boolean insertar(Equipo e) {
        String sql = "INSERT INTO equipos (codigo, marca, sistema_operativo, ram, fecha_mantenimiento, tipo_equipo, "
                + "modelo, almacenamiento, estado, fecha_registro) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getCodigo());
            ps.setString(2, e.getMarca());
            ps.setString(3, e.getSistemaOperativo());
            ps.setString(4, e.getRam());
            ps.setString(5, e.getFechaMantenimiento());
            ps.setString(6, e.getTipoEquipo());
            ps.setString(7, e.getModelo());
            ps.setString(8, e.getAlmacenamiento());
            ps.setString(9, e.getEstado());
            ps.setString(10, e.getFechaRegistro());

            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error insertar: " + ex.getMessage());
            return false;
        }
    }

    public List<Equipo> listar() {
        List<Equipo> lista = new ArrayList<>();
        String sql = "SELECT * FROM equipos";

        try (Connection conn = Conexion.conectar();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Equipo e = new Equipo(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("marca"),
                        rs.getString("sistema_operativo"),
                        rs.getString("ram"),
                        rs.getString("fecha_mantenimiento"),
                        rs.getString("tipo_equipo"),
                        rs.getString("modelo"),
                        rs.getString("almacenamiento"),
                        rs.getString("estado"),
                        rs.getString("fecha_registro")
                );
                lista.add(e);
            }

        } catch (SQLException ex) {
            System.out.println("Error listar: " + ex.getMessage());
        }
        return lista;
    }

    public boolean actualizar(Equipo e) {
        String sql = "UPDATE equipos SET codigo=?, marca=?, sistema_operativo=?, ram=?, fecha_mantenimiento=?, "
                + "tipo_equipo=?, modelo=?, almacenamiento=?, estado=?, fecha_registro=? WHERE id=?";

        try (Connection conn = Conexion.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, e.getCodigo());
            ps.setString(2, e.getMarca());
            ps.setString(3, e.getSistemaOperativo());
            ps.setString(4, e.getRam());
            ps.setString(5, e.getFechaMantenimiento());
            ps.setString(6, e.getTipoEquipo());
            ps.setString(7, e.getModelo());
            ps.setString(8, e.getAlmacenamiento());
            ps.setString(9, e.getEstado());
            ps.setString(10, e.getFechaRegistro());
            ps.setInt(11, e.getId());

            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error actualizar: " + ex.getMessage());
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM equipos WHERE id=?";

        try (Connection conn = Conexion.conectar(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.execute();
            return true;

        } catch (SQLException ex) {
            System.out.println("Error eliminar: " + ex.getMessage());
            return false;
        }
    }
}