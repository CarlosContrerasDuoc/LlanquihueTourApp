/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author carlo
 */
public class GuiaTuristico extends Persona {
    private String idioma;

    public GuiaTuristico(String idioma) {
        this.idioma = idioma;
    }

    public GuiaTuristico(String nombre, String rut, String idioma) {
        super(nombre, rut);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }
    
    
    @Override
    public String mostrarResumen(){
        return super.mostrarResumen() + " | Tipo: Guia Turistico | Idioma: " + idioma;
    }
    
}
