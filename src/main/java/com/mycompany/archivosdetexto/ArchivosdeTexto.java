/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.archivosdetexto;

// Importamos las clases necesarias para trabajar con archivos
import java.io.*;

public class ArchivosdeTexto {

    public static void main(String[] args) {

        try {
            // Creamos un objeto FileWriter para  el archivo "mis_notas.txt"
            FileWriter escritorArchivo = new FileWriter("mis_notas.txt");

            // Creamos un objeto PrintWriter para  escribir texto en el archivo
            PrintWriter impresora = new PrintWriter(escritorArchivo);

            // Notas a escribirse
            impresora.println("El aprender sobre la correcta manipulacion de archivos es esencial para el desarrollo de software");
            impresora.println("El manejo de archivos es esencial para el desarrollo de cualquier programa robusto");
            impresora.println("El manejo de archivos permite organizar la informacion de forma estructurada, generar reportes y facilitar la persistencia de datos en las aplicaciones");

            // Cerramos el archivo
            impresora.close();

            // Mostramos  mensaje consola 
            System.out.println("Notas correctamente registradas en mis_notas.txt\n");

        } catch (IOException error) {
            // Si ocurre un error, aparece en consola
            System.out.println("Error al escribir el archivo: " + error.getMessage());
        }

        try {
            // Creamos un objeto FileReader para leer el archivo
            FileReader lectorArchivo = new FileReader("mis_notas.txt");

            // Usamos BufferedReader para leer el contenido
            BufferedReader lector = new BufferedReader(lectorArchivo);

            // Creamos un arreglo de 3 líneas 
            String[] lineas = new String[3];

            // Leemos las 3 líneas del archivo 
            for (int i = 0; i < 3; i++) {
                lineas[i] = lector.readLine(); 
            }

            // Cerramos después de leer
            lector.close();

            // Mostramos las líneas en la consola
            System.out.println("Notas  desde el archivo:");
            for (int i = 0; i < 3; i++) {
                System.out.println("Nota: " + lineas[i]);
            }

        } catch (IOException error) {
            // Si ocurre un error al leer  mostramos en  consola
            System.out.println("Error al leer el archivo: " + error.getMessage());
        }
    }
}

