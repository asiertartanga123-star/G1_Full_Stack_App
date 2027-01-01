/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

/**
 *
 * @author eneko
 */
public class VeterinarioController {

    @FXML
    private BorderPane panelPrincipal;
    @FXML
    private Button btnTabAgenda;
    @FXML
    private Button btnTabHistorialClinico;
    @FXML
    private Button btnTabDiagnostico;
    
    @FXML
    public void initialize(){
        cargarVista("/vistas/Agenda.fxml");
       
    }

    @FXML
    private void onBuscarChip(ActionEvent event) {
    }

    @FXML
    private void onEspecie(ActionEvent event) {
    }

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
    private void onIncidencia(ActionEvent event) {
    }

    @FXML
    private void onCerrarSesion(ActionEvent event) {
    }

    @FXML
    private void onIrDuenos(ActionEvent event) {
    }

    @FXML
    private void btnIrMascota(ActionEvent event) {
    }

    @FXML
    private void onIrAgenda(ActionEvent event) {
        cargarVista("/vistas/Agenda.fxml");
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
    private void btnIncidencia(ActionEvent event) {
    }

    @FXML
    private void btnCerrarSesion(ActionEvent event) {
    }

    @FXML
    private void btnIrHistorial(ActionEvent event) {
        cargarVista("/vistas/HistorialClinico.fxml");
    }

    @FXML
    private void btnIrDiagnostico(ActionEvent event) {
        cargarVista("/vistas/RegistrarDiagnosticoTratamiento.fxml");
    }
    
        private void cargarVista(String ruta) {
        try {
            Parent vista = FXMLLoader.load(getClass().getResource(ruta));
            panelPrincipal.setCenter(vista);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }   
}
