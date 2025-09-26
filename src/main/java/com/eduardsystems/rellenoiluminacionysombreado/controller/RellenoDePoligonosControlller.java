package com.eduardsystems.rellenoiluminacionysombreado.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.Light;
import javafx.scene.effect.Lighting;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.*;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

import java.io.IOException;

public class RellenoDePoligonosControlller {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnColorDeg;

    @FXML
    private Button btnColorHom;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnMaterial;

    @FXML
    private Button btnTextura;

    @FXML
    private Button btnVolver;

    @FXML
    private Label lblRelleno;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onColorHom(ActionEvent actionEvent) {

        Polygon polygon = new Polygon();
        polygon.getPoints().addAll(

                -75.0, -100.0,
                75.0, -100.0,
                150.0, 0.0,
                75.0, 100.0,
                -75.0, 100.0,
                -150.0, 0.0


                );
        polygon.setFill(Color.CORNFLOWERBLUE); // relleno homogéneo

        //Añade el cubo al contenedor para que se muestre en la pantalla
        Group group = new Group(polygon);
        anchorPane.getChildren().add(group);

        //Posiciona el grupo en centro del AnchorPane
        group.setTranslateX(anchorPane.getWidth() / 2);
        group.setTranslateY(anchorPane.getHeight() / 2);


}


    public void onColorDeg(ActionEvent actionEvent) {

      /* // Crear un polígono tipo cuadrado
        Polygon square = new Polygon();
        square.getPoints().addAll(
                200.0, 150.0,
                400.0, 150.0,
                400.0, 350.0,
                200.0, 350.0
        );

        // Definir el degradado lineal
        Stop[] stops = new Stop[] {
                new Stop(0, Color.DARKSLATEBLUE),
                new Stop(1, Color.DARKRED)
        };
        LinearGradient linearGradient = new LinearGradient(
                0, 0, 1, 0, true, CycleMethod.NO_CYCLE, stops
        );

        // Aplicar degradado al relleno del cuadrado
        square.setFill(linearGradient);

        // Agregar al AnchorPane para mostrarlo en la ventana actual
        lblAnchorPane.getChildren().add(square);
    }¨¨*/

    Rectangle rect = new Rectangle();
    rect.setX(150);
    rect.setY(100);
    rect.setWidth(300);
    rect.setHeight(200);

    Stop[] stops = new Stop[] {
            new Stop(0.0, Color.WHITE),
            new Stop(0.3, Color.RED),
            new Stop(0.6, Color.ORANGE),
            new Stop(1.0, Color.DARKRED)
    };

    // Centro del degradado x=300 y=200 con radio 150 para cubrir el rectángulo
    RadialGradient radialGradient = new RadialGradient(
            0, 0, 300, 200, 150, false,
            CycleMethod.NO_CYCLE, stops);

    rect.setFill(radialGradient);

    anchorPane.getChildren().add(rect);
}

    public void onMaterial(ActionEvent actionEvent) {

        // Crear un polígono para un cuadrado (100x100)
        Polygon cuadrado = new Polygon();
        cuadrado.getPoints().addAll(
                0.0, 0.0,
                200.0, 0.0,
                200.0, 200.0,
                0.0, 200.0
        );

        // Centrar el cuadrado en la escena de 600x400
        cuadrado.setLayoutX(300 - 100);  // centroX - mitad ancho
        cuadrado.setLayoutY(200 - 100);  // centroY - mitad alto

        // Asignar color relleno (material) con brillo (Lighting effect)
        cuadrado.setFill(Color.CORNFLOWERBLUE);

        Light.Distant light = new Light.Distant();
        light.setAzimuth(45);
        Lighting lighting = new Lighting();
        lighting.setLight(light);
        lighting.setSurfaceScale(5.0);
        cuadrado.setEffect(lighting);



        anchorPane.getChildren().add(cuadrado);


    }

    public void onTextura(ActionEvent actionEvent) {

        Polygon cuadrado = new Polygon();
        cuadrado.getPoints().addAll(
                0.0, 0.0,
                200.0, 0.0,
                200.0, 200.0,
                0.0, 200.0


        );
        cuadrado.setLayoutX(300 - 100);
        cuadrado.setLayoutY(200 - 100);

        // Cargar la imagen de la textura desde recursos o ruta
        Image textura = new Image(getClass().getResourceAsStream("/Images/Imagen1.jpg"));
//D:\Mis documentos\Imagenes\Imagen1.jpg
        // Aplicar la textura con ImagePattern como relleno del polígono
        ImagePattern patron = new ImagePattern(textura);
        cuadrado.setFill(patron);

        anchorPane.getChildren().add(cuadrado);
    }


    public void onLimpiar(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/rellenoDePoligonos-view.fxml");
    }


    public void onVolver(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/main-view.fxml");
    }



}
