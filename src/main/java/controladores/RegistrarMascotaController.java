/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import modelo.Mascota;

/**
 *
 * @author eneko
 */
public class RegistrarMascotaController {

    @FXML
    private TextField txtBuscar;
    @FXML
    private TextField txtChip;
    @FXML
    private TextField txtDniDueno;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtRaza;
    @FXML
    private DatePicker dpFechaNacimiento;
    @FXML
    private TableView<?> tablaMascotas;
    @FXML
    private TableColumn<Mascota, String> colChip;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;
    @FXML
    private ComboBox<Mascota> cbEspecie;

    @FXML
    private void onAlta(ActionEvent event) {
    }

    @FXML
    private void onModificar(ActionEvent event) {
    }

    @FXML
    private void onBaja(ActionEvent event) {
    }

    @FXML
    private void onFocusBuscar(ActionEvent event) {
    }

    @FXML
    private void onFocusEspecie(ActionEvent event) {
    }

    @FXML
    private void onIncidencia(ActionEvent event) {
    }

    @FXML
    private void onCerrarSesion(ActionEvent event) {
    }

    @FXML
    private void onIrDuenos(ActionEvent event) {
    }

    @FXML
    private void onIrAgenda(ActionEvent event) {
    }

    @FXML
    private void onIrCompras(ActionEvent event) {
    }

    @FXML
    private void onIrFacturas(ActionEvent event) {
    }

    @FXML
    private void onAyudaVentana(ActionEvent event) {
    }

    @FXML
    private void onAcercaDe(ActionEvent event) {
    }

    @FXML
    private void onBuscar(KeyEvent event) {
    }
    
}
