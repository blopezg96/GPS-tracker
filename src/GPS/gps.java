/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GPS;

import javax.swing.JOptionPane;

/* Esta clase implicitamente hereda myGPS que es abstracta y ademas implementa la interfaz 
que se llama Rastreable
 */
public class gps extends myGPS {

 /////////////  PROPIEDADES /////////////////
    
    String name;
    double serial;
    
 /////////// CONSTRUCTORES DE CLASE /////////
    
    public gps(){
        
        
    }
 
/////////// METODOS GETTER Y SETTER /////////
    
    public void setName(String name) {
        
        name = this.name;
    }
    
    public void setSerial(double serial) {
        serial = this.serial;
    }
    
    public String getName() {

        return "Nombre "+ name;
    }

    public double getSerial() {

        return serial;
    }
    
    
    ///////// METODOS ABSTRACTOS IMPLEMENTADOS //////
    

    @Override
    public boolean setOn() {
        System.out.println("Sistema encendido");

        return true;
    }

    @Override
    public boolean setOf() {
        System.out.println("Sistema apagado");

        return false;
    }
    

    

    
    
    
        
        
        
        
        
    

}
