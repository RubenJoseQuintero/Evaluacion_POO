package utng.gtid232.rjqc.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer la comunicación con la base de datos PostgreSQL.
 */
public class ConexionBD {
    // Variable privada que almacena el objeto de conexión a la base de datos
    private Connection conexion;

    // Constructor: se ejecuta al crear un nuevo objeto de esta clase
    public ConexionBD() {
        try {
            // URL de conexión: especifica el protocolo, servidor, puerto y nombre de la base de datos
            String url = "jdbc:postgresql://localhost:5432/empleadosdb";
            
            // Intenta establecer la conexión usando el driver, la URL, el usuario y la contraseña
            conexion = DriverManager.getConnection(url, "postgres", "Linux");
            
        } catch (SQLException e) {
            // Si ocurre un error al conectar (ej. contraseña incorrecta), se imprime el error en consola
            e.printStackTrace();
        }
    }

    // Método público que permite a otras clases obtener el objeto 'conexion' establecido
    public Connection getConexion() {
        return conexion;
    }
}