/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
/**
 *
 * @author usuario
 */


import modelo.Estudiante;
import Modelo.Modelo;
import Vista.Vista;

public class Controlador {

    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;

        // 🔥 CONECTAR BOTONES
        vista.setRegistrarListener(e -> registrarUnEstudiante());
        vista.setMostrarListener(e -> mostrarEstudiantes());
        vista.setSalirListener(e -> System.exit(0));
    }

    private void registrarUnEstudiante() {

        int tipo = vista.elegirTipoEstudiante();
        Object[] datos = vista.pedirDatosEstudiante();
        Estudiante e;

        if (tipo == 1) {
            double bono = vista.pedirBono();
            e = new Estudiante.EstudianteBono(
                    (String) datos[0],
                    (int) datos[1],
                    (double) datos[2],
                    (double) datos[3],
                    bono
            );
        } else {
            e = new Estudiante(
                    (String) datos[0],
                    (int) datos[1],
                    (double) datos[2],
                    (double) datos[3]
            );
        }

        modelo.agregarEstudiante(e);
        vista.mostrarMensaje("Estudiante registrado");
    }

    private void mostrarEstudiantes() {
        vista.mostrarEstudiantes(modelo.getEstudiantes());
    }
}