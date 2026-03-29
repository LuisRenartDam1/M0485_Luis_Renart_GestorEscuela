/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestion;

import java.io.IOException;
import vista.VentanaCursos;


/**
 *
 * @author Luis
 */
public class Gestion {

    /**
     * @param args the command line arguments
     * @throws java.io.IOException
     */
    public static void main(String[] args) throws IOException {
        // TODO code application logic here
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaCursos().setVisible(true);
        });

    }

}
