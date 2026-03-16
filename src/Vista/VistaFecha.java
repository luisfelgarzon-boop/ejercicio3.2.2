/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author JuanA
 */

import java.util.Scanner;

public class VistaFecha {

    private Scanner sc= new Scanner(System.in);
    
    public int pedirDia() {
        System.out.print("Dia: ");
        return sc.nextInt();
    }

    public int pedirMes() {
        System.out.print("Mes: ");
        return sc.nextInt();
    }

    public int pedirAño() {
        System.out.print("Año: ");
        return sc.nextInt();
    }

    public void mostrarResultado(int diferencia) {
        System.out.println("La diferencia en dias es: " + diferencia);
    }
}

