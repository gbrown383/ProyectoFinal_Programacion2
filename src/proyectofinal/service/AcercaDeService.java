package proyectofinal.service;

import proyectofinal.dao.AcercaDeDAO;
import proyectofinal.dao.AcercaDeDAOImpl;
import proyectofinal.model.AcercaDe;

/**
 *
 * @author GlennB
 */
public class AcercaDeService {
    private final AcercaDeDAO dao = new AcercaDeDAOImpl();

    public AcercaDe obtener() throws Exception { return dao.obtener(); }
    public int actualizar(AcercaDe a) throws Exception { return dao.actualizar(a); }
}
