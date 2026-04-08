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

        Modelo modelo = new Modelo();
        Vista vista = new Vista();
        Controlador Controlador = new Controlador(modelo, vista);

    }
}