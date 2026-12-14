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
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion ) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }
    
    //Sobreescritura del metodo.
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println(" | Tipo: Paseo Lacustre | Embarcacion: " + tipoEmbarcacion);
    }
    
    //Sobreescritura del metodo de Registrable.
    //Reutiliza el resumen base con super y agrega el tipo de embarcacion.
    @Override
    public String mostrarResumen() {
    return super.mostrarResumen() + " | Tipo: Paseo Lacustre | Embarcacion: " + tipoEmbarcacion;   
    }
}
