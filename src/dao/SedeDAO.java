package dao;

import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Sede;

public class SedeDAO {

    // CREATE
    public boolean insertarSede(Sede sede) {
        String sql = "INSERT INTO sede (Codigo, Nombre, Direccion) VALUES (?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, sede.getCodigo());
            sentencia.setString(2, sede.getNombre());
            sentencia.setString(3, sede.getDireccion());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar sede: " + e.getMessage());
            return false;
        }
    }

    // READ
    public List<Sede> listarSedes() {
        List<Sede> listaSedes = new ArrayList<>();
        String sql = "SELECT Codigo, Nombre, Direccion FROM sede";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                listaSedes.add(new Sede(
                    resultado.getString("Codigo"),
                    resultado.getString("Nombre"),
                    resultado.getString("Direccion")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar sedes: " + e.getMessage());
        }
        return listaSedes;
    }

    // UPDATE
    public boolean actualizarSede(Sede sede) {
        String sql = "UPDATE sede SET Nombre = ?, Direccion = ? WHERE Codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, sede.getNombre());
            sentencia.setString(2, sede.getDireccion());
            sentencia.setString(3, sede.getCodigo());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar sede: " + e.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean eliminarSede(String codigo) {
        String sql = "DELETE FROM sede WHERE Codigo = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, codigo);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar sede: " + e.getMessage());
            return false;
        }
    }
}