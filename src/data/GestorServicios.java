/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author carlo
 */

public class GestorServicios {
    
    // Lista que permite almacenar diferentes tipos de servicios turísticos
    private List<ServicioTuristico> listaServicios;
    
    //Constructor que inicializa la lista  y carga los servicios iniciales
    public GestorServicios() {
        
        //Creamos una nueva lista vacia.
        this.listaServicios = new ArrayList<>();
        //metodo para ir agregando los servicios iniciales a la lista 
        cargarServiciosIniciales();
    }
    // Método encargado de cargar los servicios turísticos de ejemplo
    private void cargarServiciosIniciales(){ 
        //1. RutaGastronomica
        listaServicios.add (new RutaGastronomica ("Experiencia Gastronomica en Puerto Octay", 3.5, 5));
        
        // 2. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Recorrido por Lago Llanquihue", 2.5, "Yate"));

        // 3. ExcursionCultural
        listaServicios.add(new ExcursionCultural("Visita Historica a Osorno", 3.0, "Museo Historico Municipal"));

        // 4. RutaGastronomica
        listaServicios.add(new RutaGastronomica("Sabores Tipicos de Chiloe", 6.0, 4));

        // 5. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Navegacion por Lago Puyehue", 2.0, "Barcaza"));
    }
    
    //Metodo para obtener la lista de servicios turisticos
    public List <ServicioTuristico> getListaServicios(){
        return listaServicios;
    }
    
    
    public void mostrarTodosLosServicios() {
        System.out.println("========================================================================================================");
        System.out.println("                   LLANQUIHUE TOUR - CATALOGO DINAMICO DE SERVICIOS                       ");
        System.out.println("========================================================================================================\n");

        for (ServicioTuristico servicio : listaServicios) {
            // Invocación polimórfica directa
            servicio.mostrarInformacion();
        }
        
        System.out.println("\n========================================================================================================");

    }
    
    
        
        
                
    }
    
    
    
