/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author carlo
 */
//Subclase y extension de SuperClase
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

public ExcursionCultural(String lugarHistorico) {
    this.lugarHistorico = lugarHistorico;
}

public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
    super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
}

public String getLugarHistorico() {
    return lugarHistorico;
}

public void setLugarHistorico(String lugarHistorico) {
    this.lugarHistorico = lugarHistorico;
}
    
    //Sobreescritura del metodo.
@Override
public void mostrarInformacion(){
    super.mostrarInformacion();
    System.out.println(" | Tipo: Excursion Cultural | Sitio Patrimonial: " + lugarHistorico);
} 
    
    
//Sobreescritura del metodo de Registrable.
//Reutiliza el resumen base con super y agrega el sitio patrimonial visitado.
@Override
public String mostrarResumen() {
return super.mostrarResumen() + " | Tipo: Excursion Cultural | Sitio Patrimonial: " + lugarHistorico;
    }
}
