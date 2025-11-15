
package proyectofinal.dao;

import proyectofinal.model.Libro;
import java.util.List;
/**
 *
 * @author GlennB
 */
public interface LibroDAO {
    int insertar(Libro l) throws Exception;
    int actualizar(Libro l) throws Exception;
    int eliminar(int id) throws Exception;
    Libro obtenerPorId(int id) throws Exception;
    List<Libro> listar() throws Exception;
}
