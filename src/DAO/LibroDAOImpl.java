package DAO;

import MODELO.Libro;
import UTIL.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAOImpl implements LibroDAO {

    @Override
    public List<Libro> listarTodos() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                lista.add(new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getBoolean("destacado")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    @Override
    public int marcarFavorito(int id) {
        String sql = "UPDATE libros SET destacado = TRUE WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); return 0; }
    }

    @Override
    public int quitarFavorito(int id) {
        String sql = "UPDATE libros SET destacado = FALSE WHERE id = ?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); return 0; }
    }

    @Override
    public List<Libro> listarDestacados() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros WHERE destacado = TRUE";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                lista.add(new Libro(rs.getInt("id"), rs.getString("titulo"), rs.getString("autor"), rs.getBoolean("destacado")));
            }
        } catch (Exception e) { e.printStackTrace(); }
        return lista;
    }

    // Métodos restantes
    @Override public int insertar(Libro l) { return 0; }
    @Override public int actualizar(Libro l) { return 0; }
    @Override public int eliminar(int id) { return 0; }
    @Override public Libro obtenerPorId(int id) { return null; }
}