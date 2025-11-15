package proyectofinal.service;

import proyectofinal.dao.LibroDAO;
import proyectofinal.dao.LibroDAOImpl;
import proyectofinal.model.Libro;
import java.util.List;

/**
 *
 * @author GlennB
 */
public class LibroService {
    private final LibroDAO dao = new LibroDAOImpl();

    public int insertar(Libro l) throws Exception { return dao.insertar(l); }
    public int actualizar(Libro l) throws Exception { return dao.actualizar(l); }
    public int eliminar(int id) throws Exception { return dao.eliminar(id); }
    public List<Libro> listar() throws Exception { return dao.listar(); }
}