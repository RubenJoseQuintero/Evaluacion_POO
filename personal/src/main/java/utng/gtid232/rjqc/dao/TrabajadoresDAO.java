package utng.gtid232.rjqc.dao;

import utng.gtid232.rjqc.conexion.ConexionBD;
import utng.gtid232.rjqc.modelo.Personal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase DAO (Data Access Object) para gestionar las operaciones CRUD 
 * (Crear, Leer, Actualizar, Borrar) de la tabla 'trabajadores'.
 */
public class TrabajadoresDAO {
    private Connection con;

    // Constructor que inicializa la conexión usando la clase ConexionBD
    public TrabajadoresDAO() {
        con = new ConexionBD().getConexion();
    }

    // Consulta todos los registros de la base de datos y los convierte en una lista de objetos Personal
    public List<Personal> listar() throws SQLException {
        List<Personal> lista = new ArrayList<>();
        // Se seleccionan las columnas usando comillas dobles para respetar las mayúsculas de la BD
        String sql = "SELECT \"ID_Empleados\", \"Nombre\", \"Apellidos\", \"Puesto\" FROM trabajadores";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            // Cada fila de la base de datos se transforma en un objeto Personal
            lista.add(new Personal(rs.getInt("ID_Empleados"), rs.getString("Nombre"), 
                                   rs.getString("Apellidos"), rs.getString("Puesto")));
        }
        return lista;
    }

    // Inserta un nuevo trabajador en la base de datos
    public void insertar(Personal p) throws SQLException {
        // Se usa PreparedStatement para evitar inyecciones SQL y manejar los parámetros de forma segura
        String sql = "INSERT INTO trabajadores (\"Nombre\", \"Apellidos\", \"Puesto\") VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNombre());
        ps.setString(2, p.getApellidos());
        ps.setString(3, p.getPuesto());
        ps.executeUpdate();
    }

    // Actualiza los datos de un trabajador existente basándose en su ID
    public void actualizar(Personal p) throws SQLException {
        String sql = "UPDATE trabajadores SET \"Nombre\" = ?, \"Apellidos\" = ?, \"Puesto\" = ? WHERE \"ID_Empleados\" = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getNombre());
        ps.setString(2, p.getApellidos());
        ps.setString(3, p.getPuesto());
        ps.setInt(4, p.getIdEmpleado());
        ps.executeUpdate();
    }

    // Elimina un trabajador de la base de datos usando su ID único
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM trabajadores WHERE \"ID_Empleados\" = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}