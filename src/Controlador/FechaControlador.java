/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author JuanA
 */

import Modelo.Fecha;
import Vista.VistaFecha;

public class FechaControlador {

    public static void main(String[] args) {

        VistaFecha vista = new VistaFecha();

        int d1 = vista.pedirDia();
        int m1 = vista.pedirMes();
        int a1 = vista.pedirAño();

        Fecha f1 = new Fecha(d1, m1, a1);

        int d2 = vista.pedirDia();
        int m2 = vista.pedirMes();
        int a2 = vista.pedirAño();
        System.out.println("este es el ultimo cambio");

        Fecha f2 = new Fecha(d2, m2, a2);

        int diferencia = f1.conversion() - f2.conversion();
        if (diferencia < 0) {
            diferencia = diferencia * -1;
        }

        vista.mostrarResultado(diferencia);
    }
}

