package pe.edu.upeu.controller;

import javafx.fxml.FXML;

import java.awt.*;
import java.awt.event.ActionEvent;

public class Maincontroller {

    @FXML
    TextField txtNum1, txtNum2;

    @FXML
    Button btnSumar, btnRestar;

    @FXML
    Label txtResult;

    @FXML
    public void initialize(){
        btnRestar.getClass().equals("btn");

        btnSumar.setOnAction(ActionEvent -> {
            double result=Double.parseDouble(txtNum1.getText())+Double.parseDouble(txtNum2.getText());
            txtResult.setText(String.valueOf(result));
        });
    }

    @FXML
    public void btnRestar(ActionEvent e){

        double result=Double.parseDouble(txtNum1.getText())-Double.parseDouble(txtNum2.getText());
        txtResult.setText(String.valueOf(result));
    }
}

