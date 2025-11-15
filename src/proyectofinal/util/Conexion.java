/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectofinal.util;

/**
 *
 * @author GlennB
 */
import java.sql.*;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/proyecto_final";
    private static final String USER = "root";
    private static final String PASS = "1990";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}