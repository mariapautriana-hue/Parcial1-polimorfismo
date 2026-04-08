/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import modelo.Estudiante;
import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 *
 * @author usuario
 */

public class Vista extends JFrame {

   private JTextArea areaTexto;
    private JButton btnRegistrar, btnMostrar, btnSalir;

    public Vista() {
        setTitle("Sistema de Estudiantes");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(1, 3));

        btnRegistrar = new JButton("Registrar");
        btnMostrar = new JButton("Mostrar");
        btnSalir = new JButton("Salir");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnMostrar);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.SOUTH);

        setVisible(true);
    }

    public void setRegistrarListener(ActionListener listener) {
        btnRegistrar.addActionListener(listener);
    }

    public void setMostrarListener(ActionListener listener) {
        btnMostrar.addActionListener(listener);
    }

    public void setSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }

    public Object[] pedirDatosEstudiante() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre:");
        int codigo = Integer.parseInt(JOptionPane.showInputDialog(this, "Código:"));
        double notaD = Double.parseDouble(JOptionPane.showInputDialog(this, "Nota Desarrollo:"));
        double notaM = Double.parseDouble(JOptionPane.showInputDialog(this, "Nota Matemática:"));

        return new Object[]{nombre, codigo, notaD, notaM};
    }

    public double pedirBono() {
        return Double.parseDouble(JOptionPane.showInputDialog(this, "Bono:"));
    }

    public int elegirTipoEstudiante() {
        String[] opciones = {"Normal", "Con bono"};
        return JOptionPane.showOptionDialog(
                this,
                "Seleccione tipo de estudiante",
                "Tipo",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );
    }

    public void mostrarEstudiantes(ArrayList<Estudiante> estudiantes) {
        areaTexto.setText("");

        if (estudiantes.isEmpty()) {
            areaTexto.append("No hay estudiantes\n");
            return;
        }

        for (Estudiante e : estudiantes) {
            areaTexto.append(e.toString() + "\n");
        }
    }

    public void mostrarMensaje(String mensaje) {
        areaTexto.append(mensaje + "\n");
    }
}