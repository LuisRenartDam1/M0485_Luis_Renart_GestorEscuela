/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.File;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.GestorCursos;

/**
 *
 * @author Luis
 */
public class ControladorCursos {

    public static void crearCurso(String curso) {
        // Comprueba si la carpeta del curso ya existe
        if (GestorCursos.cursoExiste(curso)) {
            JOptionPane.showMessageDialog(null, "El curso ya existe",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        } else {
            GestorCursos.crearCurso(curso);
        }
    }

    public static void eliminarCurso(String curso) {
        // Comprueba si la carpeta del curso existe antes de eliminar
        if (GestorCursos.cursoExiste(curso)) {
            GestorCursos.eliminarCurso(curso);
        } else {
            JOptionPane.showMessageDialog(null, "El curso no existe",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static List<String> listarCurso() {
        List<String> cursos = GestorCursos.listarCurso();
        if (cursos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La lista de cursos está vacía",
                    "INFORMATION_MESSAGE", JOptionPane.INFORMATION_MESSAGE);
        }
        return cursos;
    }

    // En ControladorCursos
    public static boolean abrirCurso(String curso) {
        File carpeta = new File("C:/datos/" + curso.trim().toLowerCase());
        return carpeta.exists() && carpeta.isDirectory();
    }

    public static int totalAlumnos() {
        int total = GestorCursos.totalAlumnos();
        if (total == 0) {
            JOptionPane.showMessageDialog(null, "No hay alumnos",
                    "INFORMATION_MESSAGE", JOptionPane.INFORMATION_MESSAGE);
        }
        return total;
    }
}
