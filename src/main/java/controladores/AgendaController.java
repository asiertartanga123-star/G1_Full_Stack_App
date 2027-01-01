/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controladores;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

/**
 *
 * @author eneko
 */
public class AgendaController {

    @FXML
    private TextField txtBuscar;
    @FXML
    private TableView<?> tablaMascotas;
    @FXML
    private TableColumn<?, ?> colChip;
    @FXML
    private TableColumn<?, ?> colNombre;
    @FXML
    private TableColumn<?, ?> colEspecie;
    @FXML
    private TableColumn<?, ?> colDueno;
    @FXML
    private TableColumn<?, ?> colDueno1;

    @FXML
    private void onBuscarChip(KeyEvent event) {
    }
    
}
