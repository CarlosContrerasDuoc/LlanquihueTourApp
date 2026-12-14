/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author carlo
 */
public class ColaboradorExterno extends Persona {
    private String empresa;

    public ColaboradorExterno(String empresa) {
        this.empresa = empresa;
    }

    public ColaboradorExterno(String nombre, String rut, String empresa) {
        super(nombre, rut);
        this.empresa = empresa;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    

  
    @Override
    public String mostrarResumen(){
        return super.mostrarResumen() + " | Tipo: Colaborador Externo | Empresa: " + empresa;
    }
    
}
