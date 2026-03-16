/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author JuanA
 */
public class Fecha {
    private int dias;
    private int meses;
    private int años;

    public Fecha(int dias, int meses, int años){
        this.dias=dias;
        this.meses=meses;
        this.años=años;
    }
    
    
    
    public void setDias(int dias) {
        this.dias = dias;
    }

    public void setMeses(int meses) {
        this.meses = meses;
    }

    public void setAños(int años) {
        this.años = años;
    }

    public int getDias() {
        return dias;
    }

    public int getMeses() {
        return meses;
    }

    public int getAños() {
        return años;
    }
    
    public int conversion(){
        return(años*360)+(meses*30)+dias;
    }
}
