/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/* NOTA: MODIFICAR LOS METODOS PARA QUE SE GENEREN GRADOS MINUTOS Y SEGUNDOS INDEPENDIENTES 
PARA LA LATITUD Y LA LONGITUD*/
package graphicGPS;

import java.awt.event.ActionEvent;
import java.util.Random;
import javax.swing.JTextArea;
import javax.swing.Timer;

/**
 *
 * @author jammediavideo
 */
public class coordenadas {
    
   
        
    Random random = new Random();

    ///// CONSTRUCTOR
    public coordenadas() {

    }

    ////PROPIEDADES 
    char latitud;
    char longitud;
    String liveLocation;
    //// Variables para guardar coordenadas de LATITUD ///
    int LatitudGrados;
    int LatitudMinutos;
    float LatitudSegundos;
    //// Variables para guardar coordenadas de LONGITUD ///
    int LongitudGrados;
    int LongitudMinutos;
    float LongitudSegundos;
    
    float LatGD;
    float LonGD;
    String posicion_actual;
    JTextArea memory; /// En esta linea podremos crear un objeto de tipo JTextArea.
    private Timer timer;

    //// METODOS SETTER Para Latitud 
    public void setLatitudGrados() {

        LatitudGrados = (int) (Math.random() * 90);
    }

    public void setLatitudMinutos() {

        LatitudMinutos = (int) (Math.random() * 60);
    }

    public void setLatitudSegundos() {

        LatitudSegundos = (int) (Math.random() * 60);
    }
    
    //// METODOS SETTER Para Longitud
    
    public void setLongitudGrados(){
        
        LongitudGrados = (int) (Math.random() * 90);
    }
    
    public void setLongitudMinutos(){
        
        LongitudMinutos = (int) (Math.random() * 60);
    }
    
    
    public void setLongitudSegundos(){
        
        LongitudSegundos = (int) (Math.random() * 60);
    }

    public void setLat() {
        /* Este método genera un numero aleatorio que puede ser: 0 ó 1. 
        despues asignara a latitud la letra N o S según el numero que se ha almacenado en aux. 
        
        EJMPLO: si se ha asignado 0 a aux, la letra asignada será N, si no: S*/
        int aux = random.nextInt(2);

        latitud = (aux == 0) ? 'N' : 'S';

    }

    public void setLong() {

        int aux = random.nextInt(2);

        longitud = (aux == 0) ? 'E' : 'W';
    }

    public void setPactual(String pa) {

        posicion_actual = pa;

    }

    public float getGDLat() {

        return LatGD;
    }

    public float getGDLon() {

        return LonGD;
    }

    //// METODOS GETTER Para Latitud 
    public String getLatitudGrados() {

        return LatitudGrados + "°";
    }

    public String getLatitudMinutos() {

        return LatitudMinutos + "'";
    }

    public String getLatitudSegundos() {

        return LatitudSegundos + "\"";

    }
    
    //// METODOS GETTER Para Longitud
    
    public String getLongitudGrados(){
        
        return LongitudGrados + "°";
    }
    
    public String getLongitudMinutos(){
        
        return LongitudMinutos + "'";
    }
    
    public String getLongitudSegundos(){
        
        return LongitudSegundos + "\"";
    }
    
    /// METODOS GETTER PARA OBTENER EL CARACTER REFERENTE A CADA PUNTO CARDINAL

    public String getLat() {

        return "" + latitud;
    }

    public String getLong() {

        return "" + longitud;

    }

    public String getPactual() {

        return "Ultima posicion registrada: " + posicion_actual;
    }

    /* Meotodos para obtener grados, minutos y segundos de forma meramente numérica sin una String. */
    public int getLatitudNumericGrados() {

        return LatitudGrados;
    }

    public int getLatitudNumericMinutos() {

        return LatitudMinutos;
    }

    public float getLatitudNumericSegundos() {

        return LatitudSegundos;
    }
    
    public int getLongitudNumericGrados(){
        
        return LongitudGrados;
    }

    public int getLongitudNumericMinutos(){
        
        return LongitudMinutos;
        
    }
    
    public float getLongitudNumericSegundos(){
        
        return LongitudSegundos;
    }
    
  ///
    public char getLatitud() {

        return latitud;
    }

    public char getLongitud() {

        return longitud;
    }
    
    public String getliveLocation(){
        
        return liveLocation;
    }
            
            

    /// METODO PARA GENERAR COORDENADAS 
    public String Latitud() {

        setLatitudGrados();
        setLatitudMinutos();
        setLatitudSegundos();
        setLat();

        return getLatitudGrados() + getLatitudMinutos() + getLatitudSegundos() + getLat();
    }

    public String Longitud() {

        setLongitudGrados();
        setLongitudMinutos();
        setLongitudSegundos();
        setLong();

        return getLongitudGrados() + getLongitudMinutos() + getLongitudSegundos() + getLong();
    }

    
    
    /* Los métodos GMS Converter, toman como parametros los valores dados a los grados minutos y segundos 
    para Latitud y Longitud respectivamente, por lo tanto, deben existir dos metodos diferentes (Latitud y Longitud)
    */
    public void GMS_LatitudConverter(int grados, int minutos, float segundos, char LAT) {
       
        
        LatGD = (grados) + (minutos / 60) + (segundos / 3600);
        if (LAT == 'S') {
            LatGD = -LatGD;

        } else if (LAT == 'N') {
            LatGD = LatGD;
        }

        

        

    }
    
    public void GMS_LongitudConverter(int grados, int minutos, float segundos, char LON) {
        
        LonGD = (grados) + (minutos / 60) + (segundos / 3600);
        
         //// OPERACION PARA LONGITUD 
        if (LON == 'W') {
            LonGD = -LonGD;
        } else if (LON == 'E') {
            LonGD = LonGD;
        }
        
    }
    
    //// Metodo para hacer un segumiento activo.  
    public void liveTracking(){
          
        if(timer == null || !timer.isRunning()){
        timer = new Timer(1000, (ActionEvent e) -> {
            
           

            System.out.println("\rCoordenadas actuales: " + Latitud()  + ", " + Longitud());
            liveLocation = Latitud() + Longitud();
        });
        timer.start();
        
        }    
       
    
}   
    
    public void stopTracking(String liveLocation){
        if(timer != null && timer.isRunning()){
            
            timer.stop();
            
            System.out.println(liveLocation);
            timer=null;
            System.out.println("Seguimiento detenido. ");
            System.out.println("Ultima ubicacion: " + liveLocation);
        }
    }
}
        
        
        
        
        
    



