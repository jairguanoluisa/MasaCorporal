package ec.edu.espoch.imc.controller.interfaces;

import ec.edu.espoch.imc.App;
import ec.edu.espoch.imc.controller.usecase.ControladorPersona;
import java.io.IOException;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class PrimaryController {
    //atributos
    private ControladorPersona controladorPersona;
    
    @FXML
    private Label lbRespuesta;

    @FXML
    private TextField txtAltura;

    @FXML
    private TextField txtPeso;

    public PrimaryController() {
        this.controladorPersona = new ControladorPersona(this);
    }

    @FXML
    private void switchToSecondary() throws IOException {
        //App.setRoot("secondary");
    }
    
    @FXML
    private void capturarDatos() throws IOException {
        String peso = txtPeso.getText();
        String altura =  txtAltura.getText();
        
        controladorPersona.controlarDatos(peso,altura);
    }
    
    public String capturarError(String mensaje) {
        lbRespuesta.setText(mensaje);
        return mensaje;
    }
    
    public void mostrarResultado(String mensaje) {
        lbRespuesta.setText(mensaje);
    }
}
