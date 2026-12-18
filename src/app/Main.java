/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;
import data.GestorRegistro;
import javax.swing.JOptionPane;
import model.Guia;
import model.Vehiculo;
import model.Direccion;
import utils.RutInvalidoException;
import utils.LectorArchivo;
import java.util.ArrayList;

/**
 *
 * @author carlo
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
       GestorRegistro gestor = new GestorRegistro();
       LectorArchivo.leerArchivo("datos.txt", gestor);     
       
       // 1. Ingreso de datos para un Guía
       String rut = JOptionPane.showInputDialog("Ingrese RUT del Guía:");
       String nombreGuia = JOptionPane.showInputDialog("Ingrese nombre del Guía:");
       String telefono = JOptionPane.showInputDialog("Ingrese teléfono:");
       String calle = JOptionPane.showInputDialog("Ingrese calle:");
       String numeroTexto = JOptionPane.showInputDialog("Ingrese número de dirección:");
       String ciudad = JOptionPane.showInputDialog("Ingrese ciudad:");
       String especialidad = JOptionPane.showInputDialog("Ingrese especialidad:");
       String experienciaTexto = JOptionPane.showInputDialog("Ingrese años de experiencia:");

       if (rut != null && nombreGuia != null && telefono != null
        && calle != null && numeroTexto != null && ciudad != null
        && especialidad != null && experienciaTexto != null) {

    try {
        int numero = Integer.parseInt(numeroTexto);
        int experiencia = Integer.parseInt(experienciaTexto);

        Direccion direccion = new Direccion(calle, numero, ciudad);

        Guia guia = new Guia(rut, nombreGuia, telefono, direccion,
                especialidad, experiencia);

        gestor.agregar(guia);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Debe ingresar números válidos.");
    } catch (RutInvalidoException e) {
        JOptionPane.showMessageDialog(null, e.getMessage());
    }
}
       
        // 2. Ingreso de datos para un Vehículo mediante GUI
        String modelo = JOptionPane.showInputDialog(null, "Ingrese modelo del Vehículo:", "Registro de Vehículo", JOptionPane.QUESTION_MESSAGE);
        String capTexto = JOptionPane.showInputDialog(null, "Ingrese capacidad de pasajeros:", "Registro de Vehículo", JOptionPane.QUESTION_MESSAGE);

        if (modelo != null && capTexto != null) {
            try {
                int capacidad = Integer.parseInt(capTexto.trim());
                gestor.agregar(new Vehiculo(modelo, capacidad));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Capacidad inválida; no se registró el vehículo.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        // 3. Visualización del resumen completo en cuadro de diálogo
        JOptionPane.showMessageDialog(null, gestor.generarResumen(), "Llanquihue Tour - Resumen", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    

