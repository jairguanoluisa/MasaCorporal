package ec.edu.espoch.imc.modelo.implementacion;

import ec.edu.espoch.imc.modelo.interfaces.IPersonas;
import ec.edu.espoch.imc.modelo.objetos.Persona;

public class Personas implements IPersonas{
    
    public String calcularImc(Persona persona){
        String respuesta = "";
        double valor = calcular(persona.getAltura(),persona.getPeso());
        if (valor < 16.5){
            respuesta = "delgado";
        }else if (valor >= 16.5 && valor <= 24){
            respuesta = "normal";
        }else{
            respuesta = "sobrepeso";
        }
        return respuesta;
    }
    
    private double calcular(double altura, double peso){
        return peso/Math.pow(altura,2);
    }
}
