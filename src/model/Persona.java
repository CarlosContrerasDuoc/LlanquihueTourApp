/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import utils.RutInvalidoException;
import utils.ValidadorRut;

/**
 *
 * @author carlo
 */
public class Persona implements Registrable {
    private String rut;
    private String nombre;
    private String telefono;
    private Direccion direccion; // Composición

    public Persona(String rut, String nombre, String telefono, Direccion direccion)
            throws RutInvalidoException{
         
        this.rut = ValidadorRut.validar(rut); // lanza excepción si el RUT es inválido
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public String getRut() { return rut; }

    public void setRut(String rut) throws RutInvalidoException {
        this.rut = ValidadorRut.validar(rut);
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public Direccion getDireccion() { return direccion; }
    public void setDireccion(Direccion direccion) { this.direccion = direccion; }

    @Override
    public String mostrarResumen() {
        return "[PERSONA] Nombre: " + nombre + " | RUT: " + rut;
    }

    @Override
    public String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre
                + " | Teléfono: " + telefono + " | Dirección: " + direccion;
    }
    
}
