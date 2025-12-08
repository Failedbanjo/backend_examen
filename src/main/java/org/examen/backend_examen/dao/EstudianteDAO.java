package org.examen.backend_examen.dao;

import org.examen.backend_examen.modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * autor: Jair Patiño
 * fecha: 08/12/2025
 * descripción: DAO para gestión de datos de estudiantes
 * incluye operaciones CRUD y conexión a base de datos.
 */
public class EstudianteDAO {

    private static final String URL = "jdbc:mysql://localhost:3307/db_instituto";
    private static final String USER = "usuario_api";
    private static final String PASS = "password123";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiante";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Estudiante(
                        rs.getInt("id"),
                        rs.getString("cedula"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getInt("edad"),
                        rs.getBoolean("activo")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean guardar(Estudiante est) {
        String sql = "INSERT INTO estudiante (cedula, nombre, correo, edad, activo) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, est.getCedula());
            ps.setString(2, est.getNombre());
            ps.setString(3, est.getCorreo());
            ps.setInt(4, est.getEdad());
            ps.setBoolean(5, true);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // MODIFICADO: Ahora actualiza también la cédula
    public boolean actualizar(Estudiante est) {
        String sql = "UPDATE estudiante SET cedula=?, nombre=?, correo=?, edad=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, est.getCedula());
            ps.setString(2, est.getNombre());
            ps.setString(3, est.getCorreo());
            ps.setInt(4, est.getEdad());
            ps.setInt(5, est.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean cambiarEstado(int id, boolean estado) {
        String sql = "UPDATE estudiante SET activo=? WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, estado);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM estudiante WHERE id=?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}