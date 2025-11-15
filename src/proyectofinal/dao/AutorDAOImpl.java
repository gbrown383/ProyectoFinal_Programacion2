package proyectofinal.dao;

import proyectofinal.model.Autor;
import proyectofinal.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAOImpl implements AutorDAO {

    @Override
    public int insertar(Autor a) throws Exception {
        String sql = "INSERT INTO autores(nombre_autor, nacionalidad) VALUES(?,?)";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizar(Autor a) throws Exception {
        String sql = "UPDATE autores SET nombre_autor=?, nacionalidad=? WHERE id_autor=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getNacionalidad());
            ps.setInt(3, a.getId());
            return ps.executeUpdate();
        }
    }

    @Override
    public int eliminar(int id) throws Exception {
        String sql = "DELETE FROM autores WHERE id_autor=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    @Override
    public Autor obtenerPorId(int id) throws Exception {
        Autor a = null;
        String sql = "SELECT * FROM autores WHERE id_autor=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                a = new Autor();
                a.setId(rs.getInt("id_autor"));
                a.setNombre(rs.getString("nombre_autor"));
                a.setNacionalidad(rs.getString("nacionalidad"));
            }
        }
        return a;
    }

    @Override
    public List<Autor> listar() throws Exception {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                Autor a = new Autor();
                a.setId(rs.getInt("id_autor"));
                a.setNombre(rs.getString("nombre_autor"));
                a.setNacionalidad(rs.getString("nacionalidad"));
                lista.add(a);
            }
        }
        return lista;
    }
}
