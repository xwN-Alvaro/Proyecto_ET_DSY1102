package com.example.centrohidraulico_et.controller;

import com.example.centrohidraulico_et.dao.PersistenciaException;
import com.example.centrohidraulico_et.model.ComponenteHidraulico;
import com.example.centrohidraulico_et.repository.ComponenteRepository;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class MainController {

    private final ComponenteRepository repository = new ComponenteRepository();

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

    @FXML
    private void initialize() {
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

        cargarTabla();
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
        ComponenteHidraulico seleccionado = tablaTrabajos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona un trabajo de la tabla para eliminar.");
            return;
        }
        try {
            repository.eliminar(seleccionado);
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminado correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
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

    private String describir(ComponenteHidraulico registro) {
        return registro.getCodigo() + " (" + registro.getTipoNombre() + ")";
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#eef5ec", "#a9cfa1", "#1e4620");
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