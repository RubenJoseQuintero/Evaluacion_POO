package utng.gtid232.rjqc.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import utng.gtid232.rjqc.dao.TrabajadoresDAO;
import utng.gtid232.rjqc.modelo.Personal;
import java.util.Optional;

/**
 * Controlador de la interfaz gráfica. Gestiona la lógica de botones, 
 * campos de texto y la actualización de la tabla de empleados.
 */
public class PersonalController {
    // Referencias a los componentes de la interfaz definidos en el FXML
    @FXML private TextField txtNombr, txtApellidos;
    @FXML private ChoiceBox<String> cbPuesto;
    @FXML private TableView<Personal> tblInventario;
    @FXML private TableColumn<Personal, Integer> colCodigo;
    @FXML private TableColumn<Personal, String> colNombre, colApellidos, colPuesto;
    
    // Objeto para interactuar con la base de datos y lista observable para la tabla
    private TrabajadoresDAO dao = new TrabajadoresDAO();
    private ObservableList<Personal> lista = FXCollections.observableArrayList();

    /**
     * Se ejecuta automáticamente al cargar el FXML. Configura la tabla 
     * y añade un "escuchador" para detectar cuando se selecciona un registro.
     */
    @FXML
    public void initialize() {
        // Vincula las columnas de la tabla con los atributos de la clase Personal
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("idEmpleado"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellidos.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
        colPuesto.setCellValueFactory(new PropertyValueFactory<>("puesto"));
        cargarTabla();

        // Listener: Cuando el usuario hace clic en una fila, los datos pasan a los campos de texto
        tblInventario.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                txtNombr.setText(newSelection.getNombre());
                txtApellidos.setText(newSelection.getApellidos());
                cbPuesto.setValue(newSelection.getPuesto());
            }
        });
    }

    // Método para guardar un nuevo empleado en la BD
    @FXML
    public void guardar() {
        if (txtNombr.getText().isEmpty() || txtApellidos.getText().isEmpty() || cbPuesto.getValue() == null) {
            mostrarAlerta("Error", "Te faltan campos de llenar", Alert.AlertType.ERROR);
            return;
        }
        try {
            dao.insertar(new Personal(0, txtNombr.getText(), txtApellidos.getText(), cbPuesto.getValue()));
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) { 
            e.printStackTrace();
            mostrarAlerta("Error al guardar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    // Método para modificar los datos de un empleado seleccionado
    @FXML
    public void modificar() {
        Personal selected = tblInventario.getSelectionModel().getSelectedItem();
        if (selected == null) {
            mostrarAlerta("Aviso", "Selecciona un registro para modificar", Alert.AlertType.WARNING);
            return;
        }
        selected.setNombre(txtNombr.getText());
        selected.setApellidos(txtApellidos.getText());
        selected.setPuesto(cbPuesto.getValue());
        try {
            dao.actualizar(selected);
            cargarTabla();
            limpiarCampos();
        } catch (Exception e) { 
            e.printStackTrace();
            mostrarAlerta("Error al modificar", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    // Método para borrar un registro con una confirmación previa
    @FXML
    public void eliminar() {
        Personal selected = tblInventario.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "¿Seguro que quieres eliminar este empleado?");
        Optional<ButtonType> result = alert.showAndWait();
        
        if (result.isPresent() && result.get() == ButtonType.OK) {
            try {
                dao.eliminar(selected.getIdEmpleado());
                cargarTabla();
                limpiarCampos();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // Refresca la lista que se muestra en el TableView consultando la base de datos
    private void cargarTabla() {
        try {
            lista.setAll(dao.listar());
            tblInventario.setItems(lista);
        } catch (Exception e) { e.printStackTrace(); }
    }

    // Método de utilidad para mostrar alertas emergentes (pop-ups)
    private void mostrarAlerta(String t, String c, Alert.AlertType type) {
        Alert a = new Alert(type);
        a.setTitle(t);
        a.setContentText(c);
        a.showAndWait();
    }
    
    // Vacia los campos de texto después de una operación exitosa
    private void limpiarCampos() {
        txtNombr.clear();
        txtApellidos.clear();
        cbPuesto.setValue(null);
    }
}