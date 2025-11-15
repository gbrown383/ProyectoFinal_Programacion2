package proyectofinal.service;

import proyectofinal.dao.CategoriaDAO;
import proyectofinal.dao.CategoriaDAOImpl;
import proyectofinal.model.Categoria;
import java.util.List;

public class CategoriaService {
    private final CategoriaDAO dao = new CategoriaDAOImpl();

    public int insertar(Categoria c) throws Exception { return dao.insertar(c); }
    public int actualizar(Categoria c) throws Exception { return dao.actualizar(c); }
    public int eliminar(int id) throws Exception { return dao.eliminar(id); }
    public List<Categoria> listar() throws Exception { return dao.listar(); }
}
