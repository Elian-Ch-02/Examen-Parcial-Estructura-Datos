/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desarrollo.practico;

/**
 *
 * @author Elian
 */
public class DesarrolloPractico {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        listaS lista = new listaS();
        
        Data Ingieneria = new Data( "Informatica","10-08-2025", "30" , 80000, "Pablo R" );
        Data Educacion = new Data( "Educacion","10-08-2025", "30" , 80000, "Katia M" );
        Data Contabilidad = new Data( "Contabilidad","10-08-2025", "30" , 80000, "Ronney C" );
        Data Mecanica = new Data( "Mecanica","10-08-2025", "30" , 80000, "Izaack D" );
        
        System.out.println("\nTamaño: " + lista.getSize());
        
         lista.agregarAlInicio(Ingieneria);
         lista.agregarAlFinal(Mecanica);
        
        // prueba insertar
        lista.insertarAntesde(Contabilidad, "Mecanica");
        lista.insertarDespuesde(Educacion, "Informatica");
    
        System.out.println("Lista completa:");
        
        lista.imprimirLista();
       
    
         System.out.println("\nTamaño: " + lista.getSize());
         
          // prueba Eliminar 
          
         lista.eliminarElemento("Mecanica");
         
         System.out.println("\nTamaño: " + lista.getSize());
         
          // prueba Buscar por 
         
        System.out.println("\n=== Buscando elementos ===");
        Data encontrado = lista.buscarElemento("Informatica");
        if(encontrado != null){
            System.out.println("Elemento encontrado: " + encontrado);
        }
        
         System.out.println("Lista completa:");
        
        lista.imprimirLista();
        
        
    }
    
}
