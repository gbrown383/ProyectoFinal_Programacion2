package proyectofinal.service;

import proyectofinal.dao.UsuarioDAO;
import proyectofinal.dao.UsuarioDAOImpl;
import proyectofinal.model.Usuario;
import java.security.MessageDigest;
/**
 *
 * @author GlennB
 */
public class UsuarioService {
    private final UsuarioDAO usuarioDAO = new UsuarioDAOImpl();

    public Usuario login(String username, String password) throws Exception {
        Usuario u = usuarioDAO.login(username);
        if(u != null && u.getPasswordHash().equals(hash(password))) {
            return u;
        }
        return null;
    }

    public String hash(String password) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] hash = md.digest(password.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for(byte b : hash) sb.append(String.format("%02x", b));
        return sb.toString();
    }
}