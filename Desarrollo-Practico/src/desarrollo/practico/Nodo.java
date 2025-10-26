/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package desarrollo.practico;

/**
 *
 * @author Elian
 */
public class Nodo {
    
    Data data;
    Nodo link; //puntero reforencia al nodo nodo siguiente
    
   public Nodo(Data dato){
       this.data = dato;
       link = null;
   }
   
   public Nodo(Data dato, Nodo n){
       this.data = dato;
       link = n;
   }


   //get y set 
    public Data getData() {
        return data;
    }

    public void setLink(Nodo link) {
        this.link = link;
    }
    
    public Nodo getLink() {
        return link;
    }

  
    
    
    
    
    
    
}
