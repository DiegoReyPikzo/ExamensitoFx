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
    private Label resultadoRec;
    @FXML
    private Label resultadoCua;
    @FXML
    private Label resultadoCir;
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
    protected void onMoRectangulo(){
        circulin.setVisible(false);
        rectangulin.setVisible(true);
        cuadradin.setVisible(false);
        huec1.setVisible(true);
        huec2.setVisible(true);
        resultadoCir.setVisible(false);
        resultadoCua.setVisible(false);
        resultadoRec.setVisible(true);



    }
    @FXML
    protected void onMoCuadrado(){
        circulin.setVisible(false);
        rectangulin.setVisible(false);
        cuadradin.setVisible(true);
        huec1.setVisible(true);
        huec2.setVisible(false);



    }
    @FXML
    private void onCalareaCirc(){
        double PI = 3.141516;
        double rad = Double.parseDouble(huec1.getText());
        if (rad == 0) {
            System.out.println("No puedes poner 0 tilin, no funciona así");
        } else{
            resultadoCir.setText("El area del circulin: " + (PI * (rad * rad)));
            ;
        }

    }
    @FXML
    private void onCalareaCua(){
        double lado = Double.parseDouble(huec1.getText());
        if (lado == 0){
            System.out.println("No puedes poner 0 tilin, no funciona así");
        }else
        resultadoCua.setText("El area del cuadradin es: " + (lado * lado));;
        }
    @FXML
    protected void onCalAreaRec() {
        double base = Double.parseDouble(huec1.getText());
        double Alt = Double.parseDouble(huec2.getText());
        if (base == 0) {
            System.out.println("No puedes poner 0 tilin, no funciona así");
        }else
            resultadoRec.setText("El área del rectángulin es: " + (base * Alt));

        }
    }



