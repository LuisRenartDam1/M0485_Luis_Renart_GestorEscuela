/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import javax.swing.JOptionPane;
import modelo.GestorAlumnos;
import modelo.Alumno;

/**
 *
 * @author Luis
 */
public class ControladorAlumnos {

    public static List<String> mostrarAlumnos(String curso) {
        return GestorAlumnos.mostrarAlumnos(curso);
    }

    public static void añadirAlumno(String curso, Alumno a) throws FileNotFoundException {
        if (GestorAlumnos.alumnoExiste(curso, a.getDNI())) {
            JOptionPane.showMessageDialog(null, "El alumno ya está registrado",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        } else {
            GestorAlumnos.añadirAlumno(curso, a);
        }

    }

    public static void eliminarAlumno(String curso, String dni) throws FileNotFoundException, IOException {
        if (!GestorAlumnos.alumnoExiste(curso, dni)) {
            JOptionPane.showMessageDialog(null, "El alumno no está registrado",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        } else {
            GestorAlumnos.eliminarAlumno(curso, dni);

        }
    }

    public static Alumno buscarAlumno(String curso, String dni) throws FileNotFoundException {
        return GestorAlumnos.buscarAlumno(curso, dni);
    }

    public static void editarAlumno(String curso, String dni, Alumno alumnoNuevo) throws FileNotFoundException, IOException {
        if (GestorAlumnos.alumnoExiste(curso, dni)) {
            GestorAlumnos.editarAlumno(curso, dni, alumnoNuevo);
        } else {
            JOptionPane.showMessageDialog(null, "El alumno no existe",
                    "ERROR_MESSAGE", JOptionPane.ERROR_MESSAGE);
        }

    }

}
