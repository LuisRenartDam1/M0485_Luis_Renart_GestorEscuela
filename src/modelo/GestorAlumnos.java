/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Luis
 */
public class GestorAlumnos {

    public static List<String> mostrarAlumnos(String curso) {
        List<String> lista = new ArrayList<>();
        File file = new File(GestorCursos.abrirCurso(curso));
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String linea = scan.nextLine().trim();
                if (!linea.isEmpty()) {
                    lista.add(linea);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
        }
        return lista;
    }

    //recibira el nombre del curso en el controlador, en el modelo solo añade el alumno
    //recibe el nombre del curso y añade al alumno al txt
    public static void añadirAlumno(String curso, Alumno a) {
        try {
            File file = new File(GestorCursos.abrirCurso(curso));
            file.createNewFile();

            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bf = new BufferedWriter(fw);
            bf.write(a.toFile());
            bf.newLine();
            bf.close();
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }

    }

    public static void eliminarAlumno(String curso, String dni) throws IOException {
        File file = new File(GestorCursos.abrirCurso(curso));
        StringBuilder content = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains(dni)) { // compara directamente con el String
                    content.append(line).append(System.lineSeparator());
                }
            }
        }
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            bw.write(content.toString());
        }
    }

    public static Alumno buscarAlumno(String curso, String dni) throws FileNotFoundException {
        File file = new File(GestorCursos.abrirCurso(curso));
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                String[] datos = line.split(";");
                // datos[0]=nombre, datos[1]=apellido, datos[2]=edad, datos[3]=dni
                if (datos.length >= 4 && datos[3].trim().equalsIgnoreCase(dni.trim())) {
                    return new Alumno(datos[0], datos[1], Integer.parseInt(datos[2].trim()), datos[3]);
                }
            }
        }
        return null; // no encontrado
    }

    public static void editarAlumno(String curso, String dni, Alumno alumnoNuevo) throws IOException {
        File file = new File(GestorCursos.abrirCurso(curso));
        StringBuilder content = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] datos = line.split(";");
                // Compara exactamente el campo DNI (índice 3)
                if (datos.length >= 4 && datos[3].trim().equalsIgnoreCase(dni.trim())) {
                    content.append(alumnoNuevo.toFile()).append(System.lineSeparator());
                } else {
                    content.append(line).append(System.lineSeparator());
                }
            }
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, false))) {
            bw.write(content.toString());
        }
    }

    public static boolean alumnoExiste(String curso, String dni) throws FileNotFoundException {
        File file = new File(GestorCursos.abrirCurso(curso));
        try (Scanner scan = new Scanner(file)) {
            while (scan.hasNextLine()) {
                if (scan.nextLine().contains(dni)) {
                    return true;
                }
            }
        }
        return false;
    }

}
