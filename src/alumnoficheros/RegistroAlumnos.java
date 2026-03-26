/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alumnoficheros;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 *
 * @author joeli
 */
public class RegistroAlumnos {

    /**
     * @param args the command line arguments
     */
    static Scanner sc = new Scanner(System.in);
    public static File registro;

    public static void start(){
        try {
            String ruta = System.getProperty("user.dir");
            String separator = File.separator;

            String src = ruta + separator + "src";
            String carpeta = src + separator + "registro";

            File crearCarpeta = new File(carpeta);
            if (!(crearCarpeta.exists())) {
                crearCarpeta.mkdir();
            }

            registro = new File(crearCarpeta + separator + "registro.txt");
            if (!(registro.exists())) {
                registro.createNewFile();
            }
        }catch(IOException e){
        
            System.out.println("Error al iniciar");            
        }
    }

    public static void main(String[] args) {

        start();
        int opc;
        do {

            opc = menu();

            switch (opc) {
                case 1:
                    RegistroAlumnosOpciones.Agregar(registro);
                    break;
                case 2:
                    RegistroAlumnosOpciones.Mostrar(registro);
                    break;
                case 3:
                    RegistroAlumnosOpciones.Eliminar(registro);
                    break;
                case 4:
                    RegistroAlumnosOpciones.Buscar(registro);
                    break;
            }
        } while (opc != 5);
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("------------------- MENU -------------------");
        System.out.println("1 - Agregar un nuevo alumno al registro");
        System.out.println("2 - Mostrar la lista de alumnos registrados");
        System.out.println("3 - Eliminar un alumno del registro");
        System.out.println("4 - Buscar un alumno por su DNI");
        System.out.println("5 - Salir del programa");
        System.out.println("--------------------------------------------");
        int opc = sc.nextInt();
        return opc;

    }
}
