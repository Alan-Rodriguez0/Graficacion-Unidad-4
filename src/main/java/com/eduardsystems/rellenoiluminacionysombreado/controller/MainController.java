package com.eduardsystems.rellenoiluminacionysombreado.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import java.io.IOException;

public class MainController {

    @FXML
    private Button btnModelos;

    @FXML
    private Button btnRelleno;

    @FXML
    private Button btnTecnicas;

    @FXML
    private AnchorPane lblAnchorPane;

    @FXML
    private Label lblTema;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            lblAnchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    @FXML
    public void onRellen(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/rellenoDePoligonos-view.fxml");
    }
    @FXML
    public void onModelo(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/modelosBasicosDeIluminacion-view.fxml");
    }
    @FXML
    public void onTecnica(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/tecnicasDeSombreado-view.fxml");
    }

}
