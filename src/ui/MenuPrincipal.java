/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;
import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.GuiaTuristico;
import model.Vehiculo;

/**
 *
 * @author carlo
 */
public class MenuPrincipal {
    
    private GestorEntidades gestor;

    public MenuPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;
    }

    //Muestra el menu en bucle hasta que el usuario elija Salir o cierre la ventana
    public void iniciar() {
        String[] opciones = {"Agregar guia", "Agregar vehiculo", "Agregar colaborador", "Ver entidades", "Salir"};
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null, "Que deseas hacer?", "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    agregarGuia();
                    break;
                case 1:
                    agregarVehiculo();
                    break;
                case 2:
                    agregarColaborador();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, gestor.obtenerResumenes(), "Entidades registradas",
                            JOptionPane.INFORMATION_MESSAGE);
                    gestor.mostrarTodasLasEntidades(); //Salida por consola con instanceof
                    break;
            }
        } while (opcion != 4 && opcion != -1);
    }

    //Pide un dato por cuadro de dialogo; devuelve null si se cancela o queda vacio
    private String pedirDato(String mensaje) {
        String dato = JOptionPane.showInputDialog(null, mensaje);
        if (dato == null || dato.trim().isEmpty()) {
            return null;
        }
        return dato.trim();
    }

    private void agregarGuia() {
        String nombre = pedirDato("Nombre del guia:");
        String rut = pedirDato("RUT del guia:");
        String idioma = pedirDato("Idioma:");

        if (nombre == null || rut == null || idioma == null) {
            JOptionPane.showMessageDialog(null, "Registro cancelado: faltaron datos.");
            return;
        }
        GuiaTuristico guia = new GuiaTuristico(nombre, rut, idioma);
        gestor.agregarEntidad(guia);
        JOptionPane.showMessageDialog(null, "Registrado:\n" + guia.mostrarResumen());
    }

    private void agregarVehiculo() {
        String patente = pedirDato("Patente del vehiculo:");
        String capacidadTexto = pedirDato("Capacidad de pasajeros:");

        if (patente == null || capacidadTexto == null) {
            JOptionPane.showMessageDialog(null, "Registro cancelado: faltaron datos.");
            return;
        }
        try {
            int capacidad = Integer.parseInt(capacidadTexto);
            if (capacidad <= 0) {
                JOptionPane.showMessageDialog(null, "La capacidad debe ser mayor a 0.");
                return;
            }
            Vehiculo vehiculo = new Vehiculo(patente, capacidad);
            gestor.agregarEntidad(vehiculo);
            JOptionPane.showMessageDialog(null, "Registrado:\n" + vehiculo.mostrarResumen());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "La capacidad debe ser un numero entero.");
        }
    }

    private void agregarColaborador() {
        String nombre = pedirDato("Nombre del colaborador:");
        String rut = pedirDato("RUT del colaborador:");
        String empresa = pedirDato("Empresa:");

        if (nombre == null || rut == null || empresa == null) {
            JOptionPane.showMessageDialog(null, "Registro cancelado: faltaron datos.");
            return;
        }
        ColaboradorExterno colaborador = new ColaboradorExterno(nombre, rut, empresa);
        gestor.agregarEntidad(colaborador);
        JOptionPane.showMessageDialog(null, "Registrado:\n" + colaborador.mostrarResumen());
    }
}
    
    

