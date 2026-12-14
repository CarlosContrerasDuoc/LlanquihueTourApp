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
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }
    
    
    //Sobreescritura del metodo.
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.println(" | Tipo: Ruta Gastronomica | Paradas de degustacion: " + numeroDeParadas);     
    }
    
    
    //Sobreescritura del metodo de Registrable.
    //Reutiliza el resumen base con super y agrega el numero de paradas de degustacion.    
    @Override
    public String mostrarResumen() {
    return super.mostrarResumen() + " | Tipo: Ruta Gastronomica | Paradas de degustacion: " + numeroDeParadas;
   
    }
}
