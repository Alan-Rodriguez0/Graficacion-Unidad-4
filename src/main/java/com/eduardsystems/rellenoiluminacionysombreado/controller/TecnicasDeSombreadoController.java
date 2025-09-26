package com.eduardsystems.rellenoiluminacionysombreado.controller;


import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.PointLight;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

import java.io.IOException;


public class TecnicasDeSombreadoController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnSombreadoGouraud;

    @FXML
    private Button btnSombreadoPhong;

    @FXML
    private Button btnVolver;

    @FXML
    private Label lblTecnicas;


    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Sphere sphere;  // declarar aquí la variable
    private Rotate rotateY;
    private Rotate rotateX;
    private PointLight light;
    private Group group;

    @FXML
    public void initialize() {
        // código inicialización
    }

    public void onSombreadoGouraud(ActionEvent actionEvent) {
        sphere = new Sphere(150);

        // Material con color azul sin color especular (emulando Gouraud)
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.DODGERBLUE);
        material.setSpecularColor(Color.TRANSPARENT); // Sin especular para emular Gouraud
        sphere.setMaterial(material);

        group = new Group(sphere);
        anchorPane.getChildren().clear();
        anchorPane.getChildren().add(group);

        group.setTranslateX(anchorPane.getWidth() / 2);
        group.setTranslateY(anchorPane.getHeight() / 2);

        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        group.getTransforms().clear();
        group.getTransforms().addAll(rotateX, rotateY);

        light = new PointLight(Color.WHITE);
        light.setTranslateZ(-500);
        if(!anchorPane.getChildren().contains(light)) {
            anchorPane.getChildren().add(light);
        }

        AnimationTimer timer = new AnimationTimer() {
            double angle = 0;

            @Override
            public void handle(long now) {
                angle += 0.5;
                rotateY.setAngle(angle);
                rotateX.setAngle(angle / 2);

                light.setTranslateX(anchorPane.getWidth() / 2 + 200 * Math.cos(Math.toRadians(angle)));
                light.setTranslateY(anchorPane.getHeight() / 2 + 200 * Math.sin(Math.toRadians(angle)));
            }
        };
        timer.start();
    }

    public void onSombreadoPhong(ActionEvent actionEvent) {
        sphere = new Sphere(150);

        // Material con color azul y especular blanco (PhongMaterial)
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.DODGERBLUE);
        material.setSpecularColor(Color.WHITE);
        sphere.setMaterial(material);

        group = new Group(sphere);
        anchorPane.getChildren().clear();
        anchorPane.getChildren().add(group);

        group.setTranslateX(anchorPane.getWidth() / 2);
        group.setTranslateY(anchorPane.getHeight() / 2);

        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        group.getTransforms().clear();
        group.getTransforms().addAll(rotateX, rotateY);

        light = new PointLight(Color.WHITE);
        light.setTranslateZ(-500);
        if(!anchorPane.getChildren().contains(light)) {
            anchorPane.getChildren().add(light);
        }

        AnimationTimer timer = new AnimationTimer() {
            double angle = 0;

            @Override
            public void handle(long now) {
                angle += 0.5;
                rotateY.setAngle(angle);
                rotateX.setAngle(angle / 2);

                light.setTranslateX(anchorPane.getWidth() / 2 + 200 * Math.cos(Math.toRadians(angle)));
                light.setTranslateY(anchorPane.getHeight() / 2 + 200 * Math.sin(Math.toRadians(angle)));
            }
        };
        timer.start();
    }

    public void onLimpiar(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/tecnicasDeSombreado-view.fxml");
    }

    public void onVolver(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/main-view.fxml");

    }
}
