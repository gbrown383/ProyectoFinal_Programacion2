package proyectofinal.dao;

import proyectofinal.model.AcercaDe;

/**
 *
 * @author GlennB
 */
public interface AcercaDeDAO {
    AcercaDe obtener() throws Exception;
    int actualizar(AcercaDe a) throws Exception;
}
