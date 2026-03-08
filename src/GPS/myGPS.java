/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GPS;

/**
 *
 * @author jammediavideo
 */
public abstract class myGPS implements Rastreable {
    
    /* En esta clase debemos implemetar los métodos abstractos */
    
    
    @Override
    public void track(){
         System.out.println("Tracking device");
    }
    
    public void sleep(){
        System.out.println("device on sleep mode");
    }
    
    public abstract boolean setOn();
    public abstract boolean setOf();
    
}
    

