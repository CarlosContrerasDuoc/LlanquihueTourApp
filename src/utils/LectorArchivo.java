/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import data.GestorRegistro;
import model.Guia;
import model.Vehiculo;
import model.Direccion;

/**
 *
 * @author carlo
 */
public class LectorArchivo {
    
    public static void leerArchivo(String ruta, GestorRegistro gestor) {

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))){

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                 continue;
                 }

                String[] datos = linea.split(";");
                if (datos.length == 0) {
                continue;
                }
           
                if (datos[0].equals("Guia")) {
                    if (datos.length !=9){
                        continue;
                    }

                    int numero = Integer.parseInt(datos[5]);
                    int experiencia = Integer.parseInt(datos[8]);

                    Direccion direccion = new Direccion(datos[4], numero, datos[6]);

                    Guia guia = new Guia(datos[1], datos[2], datos[3],
                            direccion, datos[7], experiencia);

                    gestor.agregar(guia);

                } else if (datos[0].equals("Vehiculo")) {
                    if(datos.length !=3){
                        continue;
                    }

                    int capacidad = Integer.parseInt(datos[2]);

                    Vehiculo vehiculo = new Vehiculo(datos[1], capacidad);

                    gestor.agregar(vehiculo);
                }
            }

        } catch (IOException | RutInvalidoException | NumberFormatException e) {
            System.out.println("Error al leer los datos: " + e.getMessage());
        }
    }
}

    
