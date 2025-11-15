package proyectofinal.dao;

import proyectofinal.model.Autor;
import java.util.List;

public interface AutorDAO {
    int insertar(Autor a) throws Exception;
    int actualizar(Autor a) throws Exception;
    int eliminar(int id) throws Exception;
    Autor obtenerPorId(int id) throws Exception;
    List<Autor> listar() throws Exception;
}
