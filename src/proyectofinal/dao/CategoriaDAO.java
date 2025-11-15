package proyectofinal.dao;

import proyectofinal.model.Categoria;
import java.util.List;

public interface CategoriaDAO {
    int insertar(Categoria c) throws Exception;
    int actualizar(Categoria c) throws Exception;
    int eliminar(int id) throws Exception;
    Categoria obtenerPorId(int id) throws Exception;
    List<Categoria> listar() throws Exception;
}
