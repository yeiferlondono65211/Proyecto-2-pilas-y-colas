/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gacsm;


public class Nodo {
    private String dato,trami;
    private int CC;
    private Nodo enlace;

    public Nodo(String dato, int CC, String trami) {
        this.dato = dato;
        this.CC=CC;
        this.trami=trami;
        enlace = null;
    }

    public String getDato() {
        return dato;
    }
    public int getCC() {
        return CC;}
    public String gettrami(){
        return trami;
    }
    
    
    public void setDato(String dato) {
        this.dato = dato;
    }

    public void setCC(int CC) {
        this.CC = CC;
    }
    
    

    public void settrami(String trami) {
        this.trami = trami;
    }
    
    
    
    

    public Nodo getEnlace() {
        return enlace;
    }

    public void setEnlace(Nodo enlace) {
        this.enlace = enlace;
    }
}
