/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.parcial1.polimorfismo;

/**
 *
 * @author usuario
 */
import controlador.Controlador;
import Modelo.Modelo;
import Vista.Vista;

public class Parcial1Polimorfismo  {
    public static void main(String[] args) {

        // Crear las capas del MVC
        Modelo modelo = new Modelo();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(modelo, vista);

        // Iniciar el programa
        controlador.iniciar();
    }
}