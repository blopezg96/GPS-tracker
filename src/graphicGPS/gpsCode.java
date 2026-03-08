/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package graphicGPS;

import java.awt.Desktop;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author jammediavideo
 */
public class gpsCode extends coordenadas {

    /// CONSTRUCTOR ///
    public gpsCode() {

    }
    
 

    //// PROPIEDADES ///
    
    LocalTime hora;
    String location;
    String name;
    String serial;
    int status;
    int OnStatus;
    boolean sleepStatus = true;
    LocalTime clock = LocalTime.now();
    DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");
    LocalTime fClock = LocalTime.now(); 
    
    /// METODOS SETTER /// 
    public void setSerial(String serial) {
        this.serial = serial; 
        
    }

    public void setName(String name) {
        this.name = name;
        
    }

    public void setLocation(String location) {
        this.location = location;
    }
    
    public void setStatus(int status){
        
        this.status = status;
        
        
    }
    
    public void setOnStatus(int OnStatus){
        
        this.OnStatus = OnStatus;
        
        
    }
    
    public void setHora(LocalTime hora){
        
        this.hora = hora;
        
    } 
    
    public void setSleepStatus(boolean sleepStatus){
        
        this.sleepStatus = sleepStatus;
    }
    
    
    
    /// METODOS GETTER ///
    
    public String getSerial(){
        
        return " "+serial;
    }
    
    public String getName(){
        
        
        
        return name;
    }
    
    public String getLocation(){
        
        return location;
    }
    
    public int getStatus(){
        
        return status;
        
    }
    
    public int getOnStatus(){
        
        return OnStatus;
    }
    
    public String getHora(){
        
        return "Hora: " + hora;
    }
    
    public boolean getSleepStaus(){
        
        
        return sleepStatus;
    }
    
    
    /// METODOS ADICIONALES /// 
    
    
    public int On(){
        
        return 1;
    }
    
    public int Off(){
        
        return 0;
    }
    
   
    
    /* Metodo que sirve para generar un retraso en las lineas de el código*/
    public void delay(){
        try{
            
            Thread.sleep(4000);
            
        }catch(InterruptedException e){
            System.err.print("Proceso interrumpido inesperadamente");
            
            e.printStackTrace();
        }
    }
    
    /* Metodo para el uso correcto de el boton Track */
    public int letTrack(int status){ /* En este método, usaremos getStatus 
        como parametro para poder llevar a cabo el método letTrack, que nos permitirá usar el boton de track.*/
        
        int aux = 0;
        if(status == 1){
            aux = 1;
        }
        else if(status == 0){
            aux = 0;
        }
        
        return aux;
    } 
    
    /* Metodo para activacion de el reloj permanente : 
    Se creó una instancia correpondiente al formato de la hora deseada, despues, 
    se creó una instancia de LocalTime, alusiva al reloj donde se implementara el formato
    dado por la instancia de "format".
    
    Despues de creadas las instancias, en este método tipo String, se crea una variable local 
    donde estará almacenada la cadena arrojada implicitamente en fClock pero con la propiedad de que 
    se le podrá ya, dar el formato deseado mediante el metodo format, usando como argumento: formato. */
   
    public String ClockTime(){
        
        
        String auxClock;
        
        auxClock = fClock.format(formato);
        
        
        return auxClock;
    }
    
    public void showMap(float LatitudGD, float LongitudGD) {
        
        float lat = LatitudGD;
        float lon = LongitudGD;
        
     try{
         
        String url = String.format("https://earth.google.com/web/@%.6f,%.6f,30000a", lat, lon);
        Desktop.getDesktop().browse(new URI(url));
        
          
       
         
     }catch (Exception ex){
        
        ex.printStackTrace();
    }finally {
         System.out.println("URL localizada: "+"\"https://earth.google.com/web/search/\" + lat + \",\" + lon");
     }
        
    }
    
    
    
    
   
    
    

}
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       