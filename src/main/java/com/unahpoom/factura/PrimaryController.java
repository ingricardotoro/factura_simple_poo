package com.unahpoom.factura;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;

public class PrimaryController {

    @FXML
    private TextField txt_precio;
    @FXML
    private TextField txt_cantidad;
    @FXML
    private TextField txt_subtotal;
    @FXML
    private TextField txt_impuesto;
    @FXML
    private TextField txt_total;
    @FXML
    private Button btn_calcular;
    @FXML
    private Label lbl_total;
    @FXML
    private Label lbl_error;

    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
    
    @FXML
    private void calcular(){
        
        String precio = txt_precio.getText();
        String cantidad = txt_cantidad.getText();
        
        if(precio.isBlank() && cantidad.isBlank()){
            lbl_error.setText("Los cambos son obligatorios");
            lbl_error.setTextFill(Color.RED);
        }else{
            
            try{
                
                Double subtotal = Double.parseDouble(precio) * Double.parseDouble(cantidad);
                Double impuesto = subtotal * 0.15;
                Double total = subtotal + impuesto;

                txt_subtotal.setText(String.valueOf(subtotal));
                txt_impuesto.setText(String.valueOf(impuesto));
                txt_total.setText(String.valueOf(total));

                lbl_total.setText("TOTAL: "+ total);
                
            }catch(NumberFormatException e){
                lbl_error.setText("Solo Datos Numericos");
                lbl_error.setTextFill(Color.RED);
            }
            
        }
        
        

    }
    
    
    
}
