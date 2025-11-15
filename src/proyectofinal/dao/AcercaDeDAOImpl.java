package proyectofinal.dao;

import proyectofinal.model.AcercaDe;
import proyectofinal.util.Conexion;
import java.sql.*;

public class AcercaDeDAOImpl implements AcercaDeDAO {

    @Override
    public AcercaDe obtener() throws Exception {
        AcercaDe a = null;
        String sql = "SELECT * FROM acerca_de LIMIT 1";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            if(rs.next()) {
                a = new AcercaDe();
                a.setId(rs.getInt("id_acerca"));
                a.setCarne(rs.getString("carne"));
                a.setNombres(rs.getString("nombres_completos"));
                a.setNumeroCarne(rs.getString("numero_carne"));
                a.setFotoPath(rs.getString("ruta_foto"));
                a.setProyecto(rs.getString("nombre_proyecto"));
                a.setVersion(rs.getString("version"));
                a.setFecha(rs.getDate("fecha"));
            }
        }
        return a;
    }

    @Override
    public int actualizar(AcercaDe a) throws Exception {
        String sql = "UPDATE acerca_de SET carne=?, nombres_completos=?, numero_carne=?, ruta_foto=?, nombre_proyecto=?, version=?, fecha=? WHERE id_acerca=?";
        try(Connection conn = Conexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getCarne());
            ps.setString(2, a.getNombres());
            ps.setString(3, a.getNumeroCarne());
            ps.setString(4, a.getFotoPath());
            ps.setString(5, a.getProyecto());
            ps.setString(6, a.getVersion());
            ps.setDate(7, new java.sql.Date(a.getFecha().getTime()));
            ps.setInt(8, a.getId());
            return ps.executeUpdate();
        }
    }
}
