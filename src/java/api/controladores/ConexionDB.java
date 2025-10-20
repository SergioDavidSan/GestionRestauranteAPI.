package api.controladores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Esta clase se encarga de establecer la conexión con la base de datos MySQL.
 */
public class ConexionDB {

    // URL de la base de datos. "localhost" es tu propia PC, "3306" es el puerto de MySQL.
    private static final String URL = "jdbc:mysql://localhost:3306/restaurante_db";
    
    // Usuario de la base de datos (el que configuramos en la instalación).
    private static final String USUARIO = "root"; 
    
    // Contraseña que creaste para el usuario 'root' durante la instalación.
    // ¡¡DEBES CAMBIAR ESTO!!
    private static final String CONTRASENA = "PON_TU_PROPIA_CONTRASEÑA_AQUI";

    /**
     * Método estático para obtener una conexión a la base de datos.
     * @return un objeto de tipo Connection si la conexión es exitosa, o null si falla.
     */
    public static Connection getConnection() {
        Connection conexion = null;
        try {
            // Cargar el driver JDBC de MySQL.
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Intentar establecer la conexión.
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
            
            // Este mensaje solo es para probar, puedes quitarlo después.
            System.out.println("¡Conexión a la base de datos exitosa!");
            
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}