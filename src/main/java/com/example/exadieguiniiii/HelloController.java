package com.example.exadieguiniiii;

import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import javax.swing.*;

public class HelloController {
    @FXML
    private Button MostCua;
    @FXML
    private Button MostCir;
    @FXML
    private Button MostRec;
    @FXML
    private Button CalcuAre;
    @FXML
    private Label resultado;
    @FXML
    private TextField huec1;
    @FXML
    private TextField huec2;
    @FXML
    private Rectangle rectangulin;
    @FXML
    private Circle circulin;
    @FXML
    private  Rectangle cuadradin;

    


    @FXML
    protected void onMoCirculo(){
        circulin.setVisible(true);
        rectangulin.setVisible(false);
        cuadradin.setVisible(false);
        huec1.setVisible(true);
        huec2.setVisible(false);



    }
    @FXML
    private void onMoareaCirc(){
        double PI = 3.141516;
        double rad = Double.parseDouble(huec1.getText());
        resultado.setText("El area del circulin: " + (PI * (rad * rad)));

    }
    @FXML
    private void onMoareaCua(){
        double lado = Double.parseDouble(huec1.getText());
        resultado.setText("El area del cuadradin es: " + (lado * lado));
        }
    @FXML
    protected void onMoAreaRec() {
        double base = Double.parseDouble(huec1.getText());
        double Alt = Double.parseDouble(huec2.getText());
    }
    @FXML
    @FXML
    @FXML
    }



