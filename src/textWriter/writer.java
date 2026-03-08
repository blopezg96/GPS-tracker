package textWriter;


import java.awt.Desktop;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author jammediavideo
 */
public class writer {

    /// propiedad de la clase ///
    String rutaArchivo = "C:\\Users\\jammediavideo\\Desktop\\textos\\datos.txt";

    ///// Constructor de la clase ////
    public writer() {

    }

    ////// Propiedad donde se alamcenará el texto //////
    private String texto;

    ///// Metodo setter /////
    public void setText(String text) {

        texto = text;
    }

    //// Metodo getter ////
    public String getTexto() {

        return texto;
    }

    //// Metodos adicionales ///
    /// Metodo que guarda el texto en un archivo externo. 
    public void toTxt(String texto) {

        try ( BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo, true))) {
            writer.write(texto);
            writer.newLine();
            JOptionPane.showMessageDialog(null, "Texto guardado en " + rutaArchivo);
        } catch (IOException ex) {

            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al guardar el texto", "Procesador de texto", JOptionPane.ERROR);

        }
    }

    public void abrirArchivo() {

        File archivo = new File(rutaArchivo);
        
        if(archivo.exists()){
            try{
                Desktop.getDesktop().open(archivo);
            } catch (IOException ex){
                
                JOptionPane.showMessageDialog(null, "Archivo no encontrado");
                ex.printStackTrace();
                
            }
        } else {
            JOptionPane.showMessageDialog(null, "El archivo no existe!");
        }
    }

}
