package proyectofinal.dao;

import proyectofinal.model.Libro;
import proyectofinal.model.Autor;
import proyectofinal.model.Categoria;
import proyectofinal.util.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAOImpl implements LibroDAO {

    @Override
    public int insertar(Libro l) throws Exception {
        String sql = "INSERT INTO libros(titulo_libro, id_autor, id_categoria, anio_publicacion, stock) VALUES(?,?,?,?,?)";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAutor().getId());
            ps.setInt(3, l.getCategoria().getId());
            ps.setInt(4, l.getAnio());
            ps.setInt(5, l.getStock());
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizar(Libro l) throws Exception {
        String sql = "UPDATE libros SET titulo_libro=?, id_autor=?, id_categoria=?, anio_publicacion=?, stock=? WHERE id_libro=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getTitulo());
            ps.setInt(2, l.getAutor().getId());
            ps.setInt(3, l.getCategoria().getId());
            ps.setInt(4, l.getAnio());
            ps.setInt(5, l.getStock());
            ps.setInt(6, l.getId());
            return ps.executeUpdate();
        }
    }

    @Override
    public int eliminar(int id) throws Exception {
        String sql = "DELETE FROM libros WHERE id_libro=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    @Override
    public Libro obtenerPorId(int id) throws Exception {
        Libro l = null;
        String sql = "SELECT l.id_libro, l.titulo_libro, l.anio_publicacion, l.stock, " +
                     "a.id_autor, a.nombre_autor, " +
                     "c.id_categoria, c.nombre_categoria " +
                     "FROM libros l " +
                     "JOIN autores a ON l.id_autor = a.id_autor " +
                     "JOIN categorias c ON l.id_categoria = c.id_categoria " +
                     "WHERE l.id_libro=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                l = new Libro();
                l.setId(rs.getInt("id_libro"));
                l.setTitulo(rs.getString("titulo_libro"));
                l.setAnio(rs.getInt("anio_publicacion"));
                l.setStock(rs.getInt("stock"));

                Autor a = new Autor();
                a.setId(rs.getInt("id_autor"));
                a.setNombre(rs.getString("nombre_autor"));
                l.setAutor(a);

                Categoria c = new Categoria();
                c.setId(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre_categoria"));
                l.setCategoria(c);
            }
        }
        return l;
    }

    @Override
    public List<Libro> listar() throws Exception {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT l.id_libro, l.titulo_libro, l.anio_publicacion, l.stock, " +
                     "a.id_autor, a.nombre_autor, " +
                     "c.id_categoria, c.nombre_categoria " +
                     "FROM libros l " +
                     "JOIN autores a ON l.id_autor = a.id_autor " +
                     "JOIN categorias c ON l.id_categoria = c.id_categoria";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while(rs.next()) {
                Libro l = new Libro();
                l.setId(rs.getInt("id_libro"));
                l.setTitulo(rs.getString("titulo_libro"));
                l.setAnio(rs.getInt("anio_publicacion"));
                l.setStock(rs.getInt("stock"));

                Autor a = new Autor();
                a.setId(rs.getInt("id_autor"));
                a.setNombre(rs.getString("nombre_autor"));
                l.setAutor(a);

                Categoria c = new Categoria();
                c.setId(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre_categoria"));
                l.setCategoria(c);

                lista.add(l);
            }
        }
        return lista;
    }
}
