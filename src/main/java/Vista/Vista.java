/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import modelo.Estudiante;
import java.util.ArrayList;
import javax.swing.*;
/**
 *
 * @author usuario
 */



public class Vista extends JFrame {

    public Vista() {
        setTitle("Sistema de Estudiantes");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void mostrarMenu() {
        // No hacemos nada aquí, el menú se muestra en leerOpcion()
    }

    public int leerOpcion() {
        String input = JOptionPane.showInputDialog(this,
            "===== MENÚ =====\n" +
            "1. Registrar un estudiante\n" +
            "2. Registrar múltiples estudiantes\n" +
            "3. Mostrar todos\n" +
            "4. Filtrar por nota\n" +
            "5. Incrementar notas\n" +
            "6. Modificar notas\n" +
            "7. Salir\n\n" +
            "Seleccione una opción:"
        );

        try {
            return Integer.parseInt(input);
        } catch (Exception e) {
            return -1;
        }
    }

    public int pedirNumeroEstudiantes() {
        return Integer.parseInt(JOptionPane.showInputDialog(this, "Cantidad de estudiantes:"));
    }

    public Object[] pedirDatosEstudiante() {
        int codigo = Integer.parseInt(JOptionPane.showInputDialog(this, "Código (>21000):"));
        String nombre = JOptionPane.showInputDialog(this, "Nombre:");
        double notaD = Double.parseDouble(JOptionPane.showInputDialog(this, "Nota Desarrollo:"));
        double notaM = Double.parseDouble(JOptionPane.showInputDialog(this, "Nota Matemática:"));

        return new Object[]{nombre, codigo, notaD, notaM};
    }

    public double pedirNota(String materia) {
        return Double.parseDouble(JOptionPane.showInputDialog(this, "Nota de " + materia + ":"));
    }

    public void mostrarEstudiantes(ArrayList<Estudiante> estudiantes) {
        if (estudiantes.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay estudiantes");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("===== LISTA DE ESTUDIANTES =====\n\n");

        for (Estudiante e : estudiantes) {
            sb.append(e).append("\n");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    public double pedirNotaLimite() {
        return Double.parseDouble(JOptionPane.showInputDialog(this, "Nota límite:"));
    }

    public double pedirIncremento() {
        return Double.parseDouble(JOptionPane.showInputDialog(this, "Incremento:"));
    }

    public int pedirCodigoModificar() {
        return Integer.parseInt(JOptionPane.showInputDialog(this, "Código del estudiante:"));
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String error) {
        JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}
