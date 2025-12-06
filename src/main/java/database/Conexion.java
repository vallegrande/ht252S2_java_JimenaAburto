package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://computadora.chskcq2cswec.us-east-1.rds.amazonaws.com/computadora";
    private static final String USER = "admin";
    private static final String PASS = "123456789jimena";

    public static Connection conectar() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException ex) {
            System.out.println("Error en conexión: " + ex.getMessage());
            return null;
        }
    }
}
