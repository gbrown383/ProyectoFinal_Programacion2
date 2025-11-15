package proyectofinal.service;

import proyectofinal.dao.AutorDAO;
import proyectofinal.dao.AutorDAOImpl;
import proyectofinal.model.Autor;
import java.util.List;
/**
 *
 * @author GlennB
 */
public class AutorService {
    private final AutorDAO dao = new AutorDAOImpl();

    public int insertar(Autor a) throws Exception { return dao.insertar(a); }
    public int actualizar(Autor a) throws Exception { return dao.actualizar(a); }
    public int eliminar(int id) throws Exception { return dao.eliminar(id); }
    public List<Autor> listar() throws Exception { return dao.listar(); }
}
