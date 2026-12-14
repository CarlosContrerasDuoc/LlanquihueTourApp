/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;
import model.Vehiculo;

/**
 *
 * @author carlo
 */
public class GestorEntidades {
    //Coleccion generica que acepta cualquier clase que implemente Registrable
    private ArrayList<Registrable> listaEntidades;

    //Constructor: crea la lista vacia y carga los datos de ejemplo
    public GestorEntidades() {
        this.listaEntidades = new ArrayList<>();
        cargarEntidadesIniciales();
    }

    //Agrega objetos de distintas clases a la misma coleccion (polimorfismo)
    private void cargarEntidadesIniciales() {
        listaEntidades.add(new RutaGastronomica("Experiencia Gastronomica en Puerto Octay", 3.5, 5));
        listaEntidades.add(new PaseoLacustre("Recorrido por Lago Llanquihue", 2.5, "Yate"));
        listaEntidades.add(new ExcursionCultural("Visita Historica a Osorno", 3.0, "Museo Historico Municipal"));
        listaEntidades.add(new GuiaTuristico("Camila Soto", "12.345.678-9", "Ingles"));
        listaEntidades.add(new ColaboradorExterno("Pedro Alvarado", "11.222.333-4", "Transportes Lago Sur"));
        listaEntidades.add(new Vehiculo("ABCD-12", 15));
    }

    //Metodo usado por la GUI para registrar nuevas entidades
    public void agregarEntidad(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    public ArrayList<Registrable> getListaEntidades() {
        return listaEntidades;
    }

    //Recorre la coleccion y usa instanceof para aplicar logica segun el tipo real del objeto
    public void mostrarTodasLasEntidades() {
        System.out.println("===== LLANQUIHUE TOUR - ENTIDADES REGISTRADAS =====");

        for (Registrable entidad : listaEntidades) {
            System.out.println(entidad.mostrarResumen());

            if (entidad instanceof RutaGastronomica) {
                RutaGastronomica ruta = (RutaGastronomica) entidad;
                System.out.println("   -> Coordinar reservas en " + ruta.getNumeroDeParadas() + " locales.");
            } else if (entidad instanceof PaseoLacustre) {
                PaseoLacustre paseo = (PaseoLacustre) entidad;
                System.out.println("   -> Revisar condiciones del lago para: " + paseo.getTipoEmbarcacion());
            } else if (entidad instanceof ExcursionCultural) {
                ExcursionCultural excursion = (ExcursionCultural) entidad;
                System.out.println("   -> Gestionar entrada a: " + excursion.getLugarHistorico());
            } else if (entidad instanceof GuiaTuristico) {
                GuiaTuristico guia = (GuiaTuristico) entidad;
                System.out.println("   -> Asignar a grupos que hablen: " + guia.getIdioma());
            } else if (entidad instanceof ColaboradorExterno) {
                ColaboradorExterno colaborador = (ColaboradorExterno) entidad;
                System.out.println("   -> Contactar a la empresa: " + colaborador.getEmpresa());
            } else if (entidad instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) entidad;
                System.out.println("   -> Capacidad maxima: " + vehiculo.getCapacidadPasajeros() + " pasajeros.");
            }
        }
        System.out.println("====================================================");
    }

    //Devuelve todos los resumenes en un solo texto, pensado para mostrarlo en la GUI
    public String obtenerResumenes() {
        StringBuilder texto = new StringBuilder();
        for (Registrable entidad : listaEntidades) {
            texto.append(entidad.mostrarResumen()).append("\n");
        }
        return texto.toString();
    }
}
    

