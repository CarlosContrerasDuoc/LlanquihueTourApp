/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author carlo
 */

//SuperClase
public class ServicioTuristico implements Registrable {
    private String nombre;
    private double duracionHoras;

    public ServicioTuristico() {
    }

    public ServicioTuristico(String nombre, double duracionHoras) {
        this.nombre = nombre;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(double duracionHoras) {
        this.duracionHoras = duracionHoras;
    }
    
    //Metodo base para sobreescribir en las subclases y asi mismo aplicando polimorfismo.
    public void mostrarInformacion(){
        System.out.print("Servicio: " + nombre + " | Duracion: " + duracionHoras + " horas");
    }
    
    //Implementacion del contrato de la interfaz Registrable.
    //Devuelve el resumen base del servicio (nombre y duracion) para que las subclases lo amplien.
    @Override
    public String mostrarResumen() {
        return "Servicio: " + nombre + " | Duracion: " + duracionHoras + " horas";
        
    }
}
