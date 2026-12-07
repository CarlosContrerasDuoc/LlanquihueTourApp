/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ui;

import data.GestorServicios;

/**
 *
 * @author carlo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Instaciamos el gestor de datos
        GestorServicios gestor = new GestorServicios();
        
        //Llamamos al metodo polimorfico
        gestor.mostrarTodosLosServicios();
        
            
        
        
       
    }
    
}
