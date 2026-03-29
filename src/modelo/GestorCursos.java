/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Luis
 */
public class GestorCursos {

    private static final String RUTA_BASE = "C:/datos/";
    private String curso;

    public GestorCursos(String curso) {
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public static void crearCurso(String curso) {
        try {
            //crea la carpeta segun curso
            File folder = new File(RUTA_BASE + curso.trim().toLowerCase());
            if (!folder.exists()) {
                folder.mkdirs();
            }

            //crea documento txt en la carpeta del curso
            File file = new File(folder, "alumnos.txt");
            file.createNewFile();

        } catch (IOException e) {
            System.out.println("An error occurred");
        }

    }

    private static void eliminarTxt(File file) {
        //hay que borrar primero el txt y luego la carpeta
        if (file.isDirectory()) {
            for (File txt : file.listFiles()) {
                txt.delete();
            }
        }

        file.delete();
    }

    public static void eliminarCurso(String cursoEliminar) {
        //recorrer la lista de archivos dentro de la carpeta y luego borrar el mkdir
        File folder = new File(RUTA_BASE + cursoEliminar.trim().toLowerCase());
        if (folder.exists()) {
            eliminarTxt(folder);
        }
    }

    public static List<String> listarCurso() {
        List<String> cursos = new ArrayList<>();
        File file = new File(RUTA_BASE);
        File[] folders = file.listFiles(File::isDirectory);

        if (folders != null) {
            for (File folder : folders) {
                cursos.add(folder.getName());
            }
        }
        return cursos;
    }

    public static String abrirCurso(String curso) {
        return RUTA_BASE + curso.trim().toLowerCase() + "/alumnos.txt";
    }

    public static int totalAlumnos() {
        File file = new File(RUTA_BASE);
        File[] folders = file.listFiles(File::isDirectory);

        int count = 0;
        if (folders != null) {
            for (File folders1 : folders) {
                File alumnos = new File(folders1, "alumnos.txt");
                if (alumnos.exists()) {
                    try (Scanner scan = new Scanner(alumnos)) {
                        while (scan.hasNextLine()) {
                            scan.nextLine();
                            count++;
                        }
                    } catch (FileNotFoundException e) {
                        System.out.println("An error occurred.");
                    }
                }
            }
        }

        return count;
    }

    public static boolean cursoExiste(String curso) {
        return new File(RUTA_BASE + curso.trim().toLowerCase()).exists();
    }

}
