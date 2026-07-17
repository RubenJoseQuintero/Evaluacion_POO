package utng.gtid232.rjqc.modelo;

/**
 * Clase que representa el modelo de datos para los trabajadores.
 * Esta clase actúa como un contenedor para los datos que se muestran en la interfaz.
 */
public class Personal {
    // Atributos privados que corresponden a las columnas de la tabla en la base de datos
    private int idEmpleado;
    private String nombre;
    private String apellidos;
    private String puesto;

    // Constructor vacío: necesario para que JavaFX y algunas librerías puedan instanciar la clase automáticamente
    public Personal() {}

    // Constructor con parámetros: permite crear un objeto 'Personal' con datos específicos fácilmente
    public Personal(int idEmpleado, String nombre, String apellidos, String puesto) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.puesto = puesto;
    }

    // Getters y Setters: permiten acceder y modificar los valores privados de forma segura.
    // Los 'getters' son necesarios para que la TableView pueda leer el valor y mostrarlo.
    
    public int getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(int idEmpleado) { this.idEmpleado = idEmpleado; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
}