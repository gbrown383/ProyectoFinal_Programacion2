package proyectofinal.dao;

import proyectofinal.model.Usuario;
import proyectofinal.util.Conexion;
import java.sql.*;
/**
 *
 * @author GlennB
 */
public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public Usuario login(String username) throws Exception {
        Usuario u = null;
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario = ?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                u = new Usuario();
                u.setId(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("nombre_usuario"));
                u.setPasswordHash(rs.getString("contraseña_hash"));
                u.setRol(rs.getString("rol"));
                u.setEstado(rs.getBoolean("estado"));
            }
        }
        return u;
    }
}