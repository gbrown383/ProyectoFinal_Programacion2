package DAO;

import MODELO.Libro;
import java.util.List;

public interface LibroDAO {
    int insertar(Libro l);
    int actualizar(Libro l);
    int eliminar(int id);
    Libro obtenerPorId(int id);
    List<Libro> listarTodos();
    int marcarFavorito(int id);
    int quitarFavorito(int id);
    List<Libro> listarDestacados();
}