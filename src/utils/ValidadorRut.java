/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author carlo
 */
public class ValidadorRut {
    
    public static String validar (String rut) throws RutInvalidoException{
        rut = rut.replace (".", "").replace("-","").trim();
        
        if (!rut.matches("[0-9]+") || Long.parseLong(rut)<=0){
            throw new RutInvalidoException("El rut debe contener numeros positivos.");
        }
        return rut;
    }
      
}
