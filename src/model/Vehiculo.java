/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author carlo
 */
public class Vehiculo implements Registrable {
    private String patente;
    private int capacidadPasajeros;

    public Vehiculo(String patente, int capacidadPasajeros) {
        this.patente = patente;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }
    
    @Override
    public String mostrarResumen(){
        return "Vehiculo: " + patente + " | Tipo: Transporte | Capacidad: " + capacidadPasajeros;
    }
    
}
