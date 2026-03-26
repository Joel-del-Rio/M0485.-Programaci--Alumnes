/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package alumnoficheros;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import model.Alumno;

/**
 *
 * @author joeli
 */
public class RegistroAlumnosOpciones {

    public static Scanner sc = new Scanner(System.in);
    
    public static void Agregar(File registro) {

        try {
            FileWriter fw = new FileWriter(registro, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.println("Introduzca el nombre del alumno:");
            String nombre = sc.nextLine();
            System.out.println("Introduzca el apellido del alumno:");
            String apellido = sc.nextLine();
            System.out.println("Introduzca la edad del alumno:");
            int edad = sc.nextInt();
            sc.nextLine();
            System.out.println("Introduzca el curso del alumno:");
            String curso = sc.nextLine();
            System.out.println("Introduzca el dni del alumno:");
            String dni = sc.nextLine();
            boolean verificar = verificarDni(dni, registro);

            if (verificar) {
                Alumno alumnos = new Alumno(nombre, apellido, edad, curso, dni);

                String alumno = alumnos.toString();

                bw.write(alumno);
                bw.write(System.getProperty("line.separator"));
                bw.flush();
                bw.close();
                System.out.println("Alumno registrado correctamente");
                System.out.println("");
            } else {
                System.out.println("El DNI ya existe.");
            }

        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public static void Mostrar(File registro) {
        try {
            FileReader fr = new FileReader(registro);
            BufferedReader br = new BufferedReader(fr);

            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public static void Eliminar(File registro) {
        try {
            FileReader fr = new FileReader(registro);
            BufferedReader br = new BufferedReader(fr);

            System.out.print("Introduce el DNI: ");
            String dni = sc.nextLine();

            String linea;
            String contenido = "";
            while ((linea = br.readLine()) != null) {
                if (!linea.contains(dni)) {
                    contenido += linea + System.lineSeparator();
                }
            }
            br.close();

            FileWriter fw = new FileWriter(registro);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(contenido);
            bw.flush();
            bw.close();
            System.out.println("Alumno eliminado correctamente");
            System.out.println("");
        } catch (IOException e) {
            System.out.println("Error");
        }
    }

    public static void Buscar(File registro) {
        try {

            FileReader fr = new FileReader(registro);
            BufferedReader br = new BufferedReader(fr);
            String linea;

            System.out.print("Introduce el DNI: ");
            String dni = sc.nextLine();
            while ((linea = br.readLine()) != null) {
                if (linea.contains(dni)) {
                    System.out.println(linea);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error");
        }
    }
    
    public static boolean verificarDni(String dni, File registro){
        try{
            FileReader fr = new FileReader(registro);
            BufferedReader br = new BufferedReader(fr);

            String linea;

            while ((linea = br.readLine()) != null) {
                if (linea.contains(dni)) {
                    br.close();
                    return false;
                }
            }

            br.close();
        } catch (IOException e) {
            System.out.println("Error");
        }
        
        return true;
    }
}

