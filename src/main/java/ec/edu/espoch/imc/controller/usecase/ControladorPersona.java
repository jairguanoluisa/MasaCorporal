package ec.edu.espoch.imc.controller.usecase;

import ec.edu.espoch.imc.modelo.implementacion.Personas;
import ec.edu.espoch.imc.modelo.interfaces.IPersonas;

public class ControladorPersona {
    private IPersonas personas;

    public ControladorPersona() {
        this.personas = new Personas();
    }
    
}
