package com.example.centrohidraulico_et.controller;

import com.example.centrohidraulico_et.dao.PersistenciaException;
import com.example.centrohidraulico_et.model.BombaHidraulica;
import com.example.centrohidraulico_et.model.CajaDireccion;
import com.example.centrohidraulico_et.model.Cliente;
import com.example.centrohidraulico_et.model.ComponenteHidraulico;
import com.example.centrohidraulico_et.model.Cremallera;
import com.example.centrohidraulico_et.repository.ComponenteRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class RegistroController {

    private final ComponenteRepository repository = new ComponenteRepository();

    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cbTipo;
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
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(
                Cremallera.TIPO_NOMBRE,
                CajaDireccion.TIPO_NOMBRE,
                BombaHidraulica.TIPO_NOMBRE
        ));
        cbTipoAceite.setItems(FXCollections.observableArrayList("ATF", "ISO 46", "ISO 68"));

        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());
        actualizarCamposPorTipo();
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
    private void guardar() throws IOException {
        ComponenteHidraulico nuevo;
        try {
            nuevo = crearDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            repository.agregar(nuevo);
            limpiarFormulario();
            volverPrincipal();
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void volverPrincipal() throws IOException {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        double w = stage.getWidth() > 0 ? stage.getWidth() : 960;
        double h = stage.getHeight() > 0 ? stage.getHeight() : 560;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/centrohidraulico_et/view/main-view-1.fxml"));
        stage.setResizable(true);
        stage.setScene(new Scene(loader.load(), 960, 560));
        stage.setWidth(w);
        stage.setHeight(h);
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
        actualizarCamposPorTipo();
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
