/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mis_notas.txt1;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author GUEVARA VERA
 */
public class Mis_notasTxt1 {

public static void main(String[] args) {
    // Bloque para escribir en el archivo mis_notas.txt
    try {
        // Abrimos el archivo para escribir usando PrintWriter y FileWriter
        PrintWriter escritor = new PrintWriter(new FileWriter("mis_notas.txt"));
        
        // Este programa guarda y lee notas desde un archivo.
        // Primero escribi líneas de texto en el archivo mis_notas.txt.
        // Después lee el contenido línea por línea y muestra cada línea en consola con la palabra "Nota:" al inicio.
        
        // Escribimos las tres líneas de ejemplo en el archivo
       escritor.println("Levantarse temprano para empezar el dia con energia.");
       escritor.println("Realizar 1 hora de ejercicio al dia.");
       escritor.println("Jugar juegos de mesa con mi familia.");

        
        // Cerramos el escritor para guardar los cambios con el método .close()
        escritor.close();
        System.out.println("Archivo escrito exitosamente.");
    } catch (IOException e) {
        System.out.println("Error al escribir el archivo: " + e.getMessage());
    }

    // Este bloque sirve para leer el archivo mis_notas.txt línea por línea correctamente
    try {
        BufferedReader lector = new BufferedReader(new FileReader("mis_notas.txt"));
        String linea;
        
        // Mientras tengamos líneas que leer las mostramos por la consola
        while ((linea = lector.readLine()) != null) {
            System.out.println("Nota: " + linea);
        }

        // Cerramos el lector con utilizando el método .close().
        lector.close();
    } catch (IOException e) {
        //Mostramos por si acaso hay un error al leer el archivo
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }
}
}
