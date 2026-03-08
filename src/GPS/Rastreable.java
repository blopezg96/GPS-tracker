/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package GPS;

/**
 *
 * @author jammediavideo
 */
public interface Rastreable {
    
    
    
   static void ubicacion(){
        
        System.out.println("Generando una ubicación");
    }
    
    public abstract void track();
    public abstract void sleep();
    
            
            
    
    /* Todo objeto que haga uso de esta interfaz es rastreable*/
    
    
}
