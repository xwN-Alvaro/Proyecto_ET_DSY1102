package com.example.centrohidraulico_et.controller;

import com.example.centrohidraulico_et.dao.PersistenciaException;
import com.example.centrohidraulico_et.model.BombaHidraulica;
import com.example.centrohidraulico_et.model.CajaDireccion;
import com.example.centrohidraulico_et.model.Cliente;
import com.example.centrohidraulico_et.model.ComponenteHidraulico;
import com.example.centrohidraulico_et.model.Cremallera;
import com.example.centrohidraulico_et.repository.ComponenteRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    private final ComponenteRepository repository = new ComponenteRepository();

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtMarcaVehiculo;
    @FXML private ComboBox<String> cbTipoAceite;
    @FXML private TextField txtAnioModelo;
    @FXML private CheckBox chkConIva;

    @FXML private TextField txtCantidadRetenes;
    @FXML private CheckBox chkCromado;

    @FXML private TextField txtCantidadRodamientos;
    @FXML private CheckBox chkRectificadoSinfin;

    @FXML private TextField txtCantidadOrings;
    @FXML private CheckBox chkPulido;

    @FXML private TextField txtRutCliente;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtTelefonoCliente;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelar;

    @FXML private TableView<ComponenteHidraulico> tablaTrabajos;
    @FXML private TableColumn<ComponenteHidraulico, String> colCodigo;
    @FXML private TableColumn<ComponenteHidraulico, String> colTipo;
    @FXML private TableColumn<ComponenteHidraulico, String> colMarca;
    @FXML private TableColumn<ComponenteHidraulico, Integer> colAnio;
    @FXML private TableColumn<ComponenteHidraulico, String> colAceite;
    @FXML private TableColumn<ComponenteHidraulico, String> colCliente;
    @FXML private TableColumn<ComponenteHidraulico, String> colEstado;
    @FXML private TableColumn<ComponenteHidraulico, Integer> colHoras;
    @FXML private TableColumn<ComponenteHidraulico, Double> colValor;

    @FXML private ComboBox<String> cbEstado;
    @FXML private Label lblMensaje;

    private ComponenteHidraulico enEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(
                Cremallera.TIPO_NOMBRE,
                CajaDireccion.TIPO_NOMBRE,
                BombaHidraulica.TIPO_NOMBRE
        ));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        cbTipoAceite.setItems(FXCollections.observableArrayList("ATF", "ISO 46", "ISO 68"));
        cbEstado.setItems(FXCollections.observableArrayList(ComponenteHidraulico.ESTADOS_VALIDOS));

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoNombre()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarcaVehiculo()));
        colAnio.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getAnioModelo()));
        colAceite.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipoAceite()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCliente()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colHoras.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularHorasEntrega()));
        colValor.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().calcularTotal()));

        tablaTrabajos.setPlaceholder(new Label("No hay trabajos para mostrar."));

        limpiarFormulario();
        cargarTabla();
    }

    private void actualizarCamposPorTipo() {
        String tipo = cbTipo.getValue();
        boolean esCremallera = Cremallera.TIPO_NOMBRE.equals(tipo);
        boolean esCaja = CajaDireccion.TIPO_NOMBRE.equals(tipo);
        boolean esBomba = BombaHidraulica.TIPO_NOMBRE.equals(tipo);

        txtCantidadRetenes.setDisable(!esCremallera);
        chkCromado.setDisable(!esCremallera);
        if (!esCremallera) {
            txtCantidadRetenes.clear();
            chkCromado.setSelected(false);
        }

        txtCantidadRodamientos.setDisable(!esCaja);
        chkRectificadoSinfin.setDisable(!esCaja);
        if (!esCaja) {
            txtCantidadRodamientos.clear();
            chkRectificadoSinfin.setSelected(false);
        }

        txtCantidadOrings.setDisable(!esBomba);
        chkPulido.setDisable(!esBomba);
        if (!esBomba) {
            txtCantidadOrings.clear();
            chkPulido.setSelected(false);
        }
    }

    @FXML
    private void onRegistrar() {
        ComponenteHidraulico componente;
        try {
            componente = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (enEdicion == null) {
                repository.agregar(componente);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(componente) + " registrado correctamente.");
            } else {
                componente.setEstado(enEdicion.getEstado());
                repository.editar(componente);
                cargarTabla();
                limpiarFormulario();
                mostrarExito(describir(componente) + " actualizado correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onEditar() {
        ComponenteHidraulico seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un trabajo de la tabla para editar.");
            return;
        }
        enEdicion = seleccionado;
        cbTipo.setValue(seleccionado.getTipoNombre());
        cbTipo.setDisable(true);
        actualizarCamposPorTipo();
        txtCodigo.setText(seleccionado.getCodigo());
        txtMarcaVehiculo.setText(seleccionado.getMarcaVehiculo());
        cbTipoAceite.setValue(seleccionado.getTipoAceite());
        txtAnioModelo.setText(String.valueOf(seleccionado.getAnioModelo()));
        if (seleccionado instanceof Cremallera cre) {
            txtCantidadRetenes.setText(String.valueOf(cre.getCantidadRetenes()));
            chkCromado.setSelected(cre.isCromado());
        } else if (seleccionado instanceof CajaDireccion caj) {
            txtCantidadRodamientos.setText(String.valueOf(caj.getCantidadRodamientos()));
            chkRectificadoSinfin.setSelected(caj.isRectificadoSinfin());
        } else if (seleccionado instanceof BombaHidraulica bom) {
            txtCantidadOrings.setText(String.valueOf(bom.getCantidadOrings()));
            chkPulido.setSelected(bom.isPulido());
        }
        chkConIva.setSelected(seleccionado.isConIva());
        if (seleccionado.getCliente() != null) {
            txtRutCliente.setText(seleccionado.getCliente().getRut());
            txtNombreCliente.setText(seleccionado.getCliente().getNombreCompleto());
            txtTelefonoCliente.setText(seleccionado.getCliente().getTelefono());
        }
        btnRegistrar.setText("Guardar cambios");
        btnCancelar.setDisable(false);
        txtMarcaVehiculo.requestFocus();
        mostrarInfo("Editando " + describir(seleccionado) + ". Modifica los datos y presiona Guardar cambios.");
    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        mostrarInfo("Edición cancelada.");
    }

    @FXML
    private void onEliminar() {
        ComponenteHidraulico seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un trabajo de la tabla para eliminar.");
            return;
        }
        try {
            repository.eliminar(seleccionado);
            if (enEdicion != null && enEdicion.getCodigo().equalsIgnoreCase(seleccionado.getCodigo())) {
                limpiarFormulario();
            }
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void cambiarEstado() {
        ComponenteHidraulico seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        String nuevoEstado = cbEstado.getValue();
        if (seleccionado == null || nuevoEstado == null) {
            mostrarError("Selecciona un trabajo y el estado siguiente.");
            return;
        }
        try {
            seleccionado.setEstado(nuevoEstado);
            repository.editar(seleccionado);
            cargarTabla();
            mostrarExito("Estado actualizado a " + nuevoEstado + ".");
        } catch (IllegalArgumentException | PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void eliminarTrabajo() {
        onEliminar();
    }

    @FXML
    private void irAFormulario() throws IOException {
        Stage stage = (Stage) tablaTrabajos.getScene().getWindow();
        double w = stage.getWidth() > 0 ? stage.getWidth() : 960;
        double h = stage.getHeight() > 0 ? stage.getHeight() : 560;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/centrohidraulico_et/view/resgistro-view.fxml"));
        stage.setResizable(true);
        stage.setScene(new Scene(loader.load(), 960, 560));
        stage.setWidth(w);
        stage.setHeight(h);
    }

    private void cargarTabla() {
        try {
            repository.cargar();
            tablaTrabajos.setItems(FXCollections.observableArrayList(repository.listar()));
        } catch (PersistenciaException e) {
            tablaTrabajos.setItems(FXCollections.observableArrayList(repository.listar()));
            mostrarError("Error al leer la información: " + e.getMessage());
        }
        tablaTrabajos.refresh();
    }

    private ComponenteHidraulico crearDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo.");
        }
        int anio = leerEntero(txtAnioModelo.getText(), "Año modelo: debe ser un número entero.");

        Cliente cliente = new Cliente();
        cliente.setRut(txtRutCliente.getText());
        cliente.setNombreCompleto(txtNombreCliente.getText());
        cliente.setTelefono(txtTelefonoCliente.getText());

        String codigo = txtCodigo.getText();
        boolean conIva = chkConIva.isSelected();
        String estado = "En diagnóstico";
        String marca = txtMarcaVehiculo.getText();
        String aceite = cbTipoAceite.getValue();

        if (Cremallera.TIPO_NOMBRE.equals(tipo)) {
            int retenes = leerEntero(txtCantidadRetenes.getText(), "Cantidad de retenes: debe ser un número entero.");
            return new Cremallera(anio, codigo, conIva, estado, marca, aceite, retenes, chkCromado.isSelected(), cliente);
        }
        if (CajaDireccion.TIPO_NOMBRE.equals(tipo)) {
            int rodamientos = leerEntero(txtCantidadRodamientos.getText(), "Cantidad de rodamientos: debe ser un número entero.");
            return new CajaDireccion(anio, codigo, conIva, estado, marca, aceite, rodamientos, chkRectificadoSinfin.isSelected(), cliente);
        }
        int orings = leerEntero(txtCantidadOrings.getText(), "Cantidad de o-rings: debe ser un número entero.");
        return new BombaHidraulica(anio, codigo, conIva, estado, marca, aceite, orings, chkPulido.isSelected(), cliente);
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void limpiarFormulario() {
        enEdicion = null;
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        txtCodigo.clear();
        txtMarcaVehiculo.clear();
        cbTipoAceite.setValue(null);
        txtAnioModelo.clear();
        chkConIva.setSelected(false);
        txtCantidadRetenes.clear();
        chkCromado.setSelected(false);
        txtCantidadRodamientos.clear();
        chkRectificadoSinfin.setSelected(false);
        txtCantidadOrings.clear();
        chkPulido.setSelected(false);
        txtRutCliente.clear();
        txtNombreCliente.clear();
        txtTelefonoCliente.clear();
        btnRegistrar.setText("Registrar");
        btnCancelar.setDisable(true);
        actualizarCamposPorTipo();
        tablaTrabajos.getSelectionModel().clearSelection();
    }

    private String describir(ComponenteHidraulico registro) {
        return registro.getCodigo() + " (" + registro.getTipoNombre() + ")";
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
    }

    private void mostrarInfo(String mensaje) {
        mostrarMensaje(mensaje, "#eef3f8", "#a8c1d9", "#1f3a56");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#fbeeee", "#e0a3a3", "#8a1f1f");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
}