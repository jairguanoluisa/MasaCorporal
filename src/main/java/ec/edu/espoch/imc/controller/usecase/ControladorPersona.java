package ec.edu.espoch.imc.controller.usecase;

import ec.edu.espoch.imc.controller.interfaces.PrimaryController;
import ec.edu.espoch.imc.modelo.implementacion.Personas;
import ec.edu.espoch.imc.modelo.interfaces.IPersonas;
import ec.edu.espoch.imc.modelo.objetos.Persona;

public class ControladorPersona {
    private IPersonas personas;
    private PrimaryController primaryController;

    public ControladorPersona(PrimaryController primaryController) {
        this.personas = new Personas();
        this.primaryController = primaryController;
    }
    
    public void controlarDatos(String peso,String altura){
        try {
            double alt = Double.parseDouble(altura);
            double pso = Double.parseDouble(peso);
            Persona persona1 = new Persona();
            persona1.setAltura(alt);
            persona1.setPeso(pso);
            String valor = personas.calcularImc(persona1);
            primaryController.mostrarResultado(valor); //resultado de todo lo que está en el modelo
            
        } catch (Exception e) {
            primaryController.capturarError("Error...");
        }
    }
    
}
