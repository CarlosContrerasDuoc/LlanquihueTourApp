/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import utils.RutInvalidoException;

/**
 *
 * @author carlo
 */
public class Guia extends Persona {
    private String especialidad;
    private int aniosExperiencia ;
    
    //Constructor
    public Guia(String rut, String nombre, String telefono, Direccion direccion,
                String especialidad, int aniosExperiencia) throws RutInvalidoException {
        super(rut, nombre, telefono, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getEspecialidad(){ 
        return especialidad; 
    }
    public void setEspecialidad (String especialidad){
        this.especialidad = especialidad; 
    }

    public int getAniosExperiencia(){ 
        return aniosExperiencia;
    }
    public void setAniosExperiencia(int aniosExperiencia){
        this.aniosExperiencia = aniosExperiencia;
    }

    
    @Override
    public String mostrarResumen() {
    return "[GUIA] Nombre: " + getNombre()
            + " | RUT: " + getRut()
            + " | Teléfono: " + getTelefono()
            + " | Dirección: " + getDireccion()
            + " | Especialidad: " + especialidad
            + " | Experiencia: " + aniosExperiencia + " años";
}
    @Override
    public String toString() {
        return super.toString() + " | Especialidad: " + especialidad
                + " | Experiencia: " + aniosExperiencia + " años";
    }

    
    
}
