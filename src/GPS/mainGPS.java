/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GPS;

import javax.swing.JOptionPane;

/**
 *
 * @author jammediavideo
 */
public class mainGPS extends gps implements Rastreable {                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                
    
    
    
    public static void main(String [] args){
        
       mainGPS modulo = new mainGPS();
        
       modulo.setName(JOptionPane.showInputDialog("Ingrese un nombre: "));
       modulo.setSerial(Integer.parseInt(JOptionPane.showInputDialog("Numero de serie: ")));
                               
       
        System.out.println("Mostrando informacion de el módulo: ");
        JOptionPane.showMessageDialog(null, "Nombre de el modulo"+modulo.getName());
        JOptionPane.showMessageDialog(null, "Numero serial: "+modulo.getSerial());
        
        if(modulo.setStatus() == true){
            do{
            modulo.setOn();
            Rastreable.ubicacion(); /// para invocar un método estatico de una interfaz, es necesario referenciarlo desde la interfaz. 
                                    /// en este caso Rastreable es la interfaz, y ubicación es el método estatico de esta.
            } while (true);
        
        
            
        }
        else if(modulo.setStatus() == false){
            modulo.setOf();
            
            try{
                
                Thread.sleep(2000);
                
                
            } catch (InterruptedException e){
                
                System.out.println("Funcion Interrumpida");
                e.printStackTrace();
            }
            
            modulo.sleep();
                    
            
        }
        
        
        
        
        
    }
    
    /////// METODOS ADICIONALES /////////
    
    public boolean setStatus(){
        int aux;
        boolean status = false;
        int loopController = 0;
        
        do{
        aux = Integer.parseInt(JOptionPane.showInputDialog("Presione [1] para encender el modulo\n"
                + "Presione [2] para apagar el modulo"));
        
        if(aux == 1){
            
            status = true;
            loopController = 1;
        }else 
            if(aux == 0){
                
                status = false;
                loopController = 1;
            }
            else 
                if(aux != 0 && aux !=1){
                    JOptionPane.showMessageDialog(null, "Valores aceptados: [1] y [2]");
                    loopController = 2;
            }
        }while (loopController == 2 );
        
        return status;
        
    }
    
    public String getUbicacion(){
        
        return "Ubicacion de modulo ";
    }
    
}
