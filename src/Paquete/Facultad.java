/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public enum Facultad {
    INGENIERIA(1000), CIENCIAS(1000), MEDICINA(1000), HUMANAS(1000), ARTES(1000);
    
    private final int precio;
    
    private Facultad(int precio) {
        this.precio = precio;
    }
    
    public int getPrecio() {
        return precio;
    }
}
