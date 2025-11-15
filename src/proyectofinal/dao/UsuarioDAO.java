package proyectofinal.dao;

import proyectofinal.model.Usuario;

/**
 *
 * @author GlennB
 */
public interface UsuarioDAO {
    Usuario login(String username) throws Exception;
}