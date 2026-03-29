/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Luis
 */
public class Alumno {

    private String nombre;
    private String apellido;
    private int edad;
    private String DNI;

    public Alumno(String nombre, String apellido, int edad, String DNI) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.DNI = DNI;
    }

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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    //Convierte el alumno a formato CSV para guardar en archivo, para el uso de split()
    public String toFile() {
        return nombre + ";" + apellido + ";" + edad + ";" + DNI;
    }

    //Crea un objeto Alumno desde una línea de texto
    public Alumno fromLine(String linea) {
        String[] datos = linea.split(",");
        String nombre = datos[0];
        String apellido = datos[1];
        int edad = Integer.parseInt(datos[2]);
        String dni = datos[3];

        return new Alumno(nombre, apellido, edad, dni);

    }

    //Muestra la información formateada
    @Override
    public String toString() {
        return "Alumno: " + nombre + " " + apellido + " | Edad: " + edad + " | DNI: " + DNI;
    }

}

