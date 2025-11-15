package model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * La clase ConexionBD gestiona la conexión con la base de datos.
 * Utiliza el patrón Singleton para asegurar una única instancia de la conexión.
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3307/empleadosdb";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    // 🔹 Conexión única (singleton)
    private static Connection connection = null;

    /**
     * Obtiene la conexión a la base de datos.
     * Si la conexión no existe o está cerrada, crea una nueva.
     *
     * @return La conexión a la base de datos.
     */
    public static Connection getConnection() {

        try {
            // Si no existe o está cerrada, la creamos
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("🔗 Conexión establecida (única instancia)");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al conectar a BD: " + e.getMessage());
        }

        return connection;
    }

    /**
     * Cierra la conexión a la base de datos si está abierta.
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("🔌 Conexión cerrada");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error al cerrar BD: " + e.getMessage());
        }
    }
}
