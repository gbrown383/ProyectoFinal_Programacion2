package proyectofinal.dao;

import proyectofinal.model.Categoria;
import proyectofinal.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAOImpl implements CategoriaDAO {

    @Override
    public int insertar(Categoria c) throws Exception {
        String sql = "INSERT INTO categorias(nombre_categoria) VALUES(?)";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizar(Categoria c) throws Exception {
        String sql = "UPDATE categorias SET nombre_categoria=? WHERE id_categoria=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getId());
            return ps.executeUpdate();
        }
    }

    @Override
    public int eliminar(int id) throws Exception {
        String sql = "DELETE FROM categorias WHERE id_categoria=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    @Override
    public Categoria obtenerPorId(int id) throws Exception {
        Categoria c = null;
        String sql = "SELECT * FROM categorias WHERE id_categoria=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                c = new Categoria();
                c.setId(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre_categoria"));
            }
        }
        return c;
    }

    @Override
    public List<Categoria> listar() throws Exception {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categorias";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                Categoria c = new Categoria();
                c.setId(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre_categoria"));
                lista.add(c);
            }
        }
        return lista;
    }
}
