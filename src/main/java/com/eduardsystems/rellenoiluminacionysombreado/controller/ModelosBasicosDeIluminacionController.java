package com.eduardsystems.rellenoiluminacionysombreado.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Point3D;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;

import java.io.IOException;

public class ModelosBasicosDeIluminacionController {

    @FXML
    private AnchorPane anchorPane;

    @FXML
    private Button btnLimpiar;

    @FXML
    private Button btnLuzAmb;

    @FXML
    private Button btnLuzDif;

    @FXML
    private Button btnLuzEsp;

    @FXML
    private Button btnVolver;

    @FXML
    private Label lblModelos;

    private void cargarEscena (String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            anchorPane.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Box cubo;
    private Rotate rotateX;
    private Rotate rotateY;
    private Rotate rotateZ;



    public void onLuzAmb(javafx.event.ActionEvent actionEvent) {

        // Crear cubo verde
        cubo = new Box(150, 150, 150);
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.GREEN);
        cubo.setMaterial(material);

        // Rotaciones
        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        rotateZ = new Rotate(0, Rotate.Z_AXIS);
        cubo.getTransforms().addAll(rotateX, rotateY, rotateZ);

        // Luz ambiental
        AmbientLight luzAmbiental = new AmbientLight(Color.WHITE);

        // Grupo 3D con cubo y luz
        Group grupo3D = new Group(cubo, luzAmbiental);

        // Poner grupo 3D dentro del AnchorPane
        anchorPane.getChildren().add(grupo3D);

        // Posicionar grupo 3D en el AnchorPane (centrado)
        grupo3D.setTranslateX(anchorPane.getWidth() / 2);
        grupo3D.setTranslateY(anchorPane.getHeight() / 2);

        // Animación de rotación
        AnimationTimer anim = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateX.setAngle(rotateX.getAngle() + 0.5);
                rotateY.setAngle(rotateY.getAngle() + 0.5);
                rotateZ.setAngle(rotateZ.getAngle() + 0.5);
            }
        };
        anim.start();
    }

    public void onLuzDif(ActionEvent actionEvent) {
        // Crear cubo verde igual que antes
        cubo = new Box(150, 150, 150);
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.GREEN);
        cubo.setMaterial(material);

        // Rotaciones
        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        rotateZ = new Rotate(0, Rotate.Z_AXIS);
        cubo.getTransforms().addAll(rotateX, rotateY, rotateZ);

        // Crear luz direccional para simular luz difusa
        DirectionalLight luzDifusa = new DirectionalLight();
        luzDifusa.setColor(Color.WHITE);
        luzDifusa.setDirection(new Point3D(-1, -1, -1)); // Dirección de la luz

        /*new Point3D(1, 0, 0) para que la luz venga desde la derecha

         new Point3D(0, -1, 0) para que la luz venga desde arriba hacia abajo

         new Point3D(0, 0, -1) para que venga desde el frente*/

        // Grupo 3D con cubo y luz difusa
        Group grupo3D = new Group(cubo, luzDifusa);

        anchorPane.getChildren().add(grupo3D);

        grupo3D.setTranslateX(anchorPane.getWidth() / 2);
        grupo3D.setTranslateY(anchorPane.getHeight() / 2);

        // Animación como antes
        AnimationTimer anim = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateX.setAngle(rotateX.getAngle() + 0.5);
                rotateY.setAngle(rotateY.getAngle() + 0.5);
                rotateZ.setAngle(rotateZ.getAngle() + 0.5);
            }
        };

        anim.start();

    }
    public void onLuzEsp(ActionEvent actionEvent) {
        // Cubo verde con material phong
        cubo = new Box(150, 150, 150);
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.GREEN);
        material.setSpecularColor(Color.WHITE); // Luz especular blanca
        cubo.setMaterial(material);

        // Rotación en 3 ejes
        rotateX = new Rotate(0, Rotate.X_AXIS);
        rotateY = new Rotate(0, Rotate.Y_AXIS);
        rotateZ = new Rotate(0, Rotate.Z_AXIS);
        cubo.getTransforms().addAll(rotateX, rotateY, rotateZ);

        // Luz ambiental para base
        AmbientLight luzAmbiental = new AmbientLight(Color.color(0.3, 0.3, 0.3));

        // Luz direccional para iluminación y especular
        DirectionalLight luzDireccional = new DirectionalLight(Color.WHITE);
        luzDireccional.setDirection(new Point3D(0, -1, 0));

        // Grupo 3D con cubo y luces
        Group grupo3D = new Group(cubo, luzAmbiental, luzDireccional);

        anchorPane.getChildren().add(grupo3D);

        grupo3D.setTranslateX(anchorPane.getWidth() / 2);
        grupo3D.setTranslateY(anchorPane.getHeight() / 2);

        // Animación de rotación continua
        AnimationTimer anim = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateX.setAngle(rotateX.getAngle() + 0.5);
                rotateY.setAngle(rotateY.getAngle() + 0.5);
                rotateZ.setAngle(rotateZ.getAngle() + 0.5);
            }
        };
        anim.start();
    }



    public void onLimpiar(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/modelosBasicosDeIluminacion-view.fxml");
    }

    public void onVolver(ActionEvent actionEvent) {
        cargarEscena("/com/eduardsystems/rellenoiluminacionysombreado/main-view.fxml");
    }
}
