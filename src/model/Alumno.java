/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author joeli
 */
public class Alumno {
    
    private String nombre;
    private String apellido;
    private String curso;
    private String dni;
    private int edad;
    
    //CONSTRUCTOR//

    public Alumno(String nombre, String apellido,int edad, String curso, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.curso = curso;
        this.dni = dni;
        this.edad = edad;
    }
    
    //GETTERS & SETTERS//

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    @Override
    public String toString() {
        return "Alumno nombre=" + nombre + ", apellido=" + apellido + ", edad=" + edad + ", curso=" + curso + ", dni=" + dni;
    }    
}
