/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package ui;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 *
 * @author josue
 */
public class MainController implements Initializable {

    @FXML
    private TextField txtUser;
    @FXML
    private Button btnBuscar;
    @FXML
    private Label lblEstado;
    @FXML
    private Label lblNombre;
    @FXML
    private Label lblBio;
    @FXML
    private Label lblSeg;
    @FXML
    private ListView<?> lstRepos;
    @FXML
    private PieChart chartLenguajes;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
}
