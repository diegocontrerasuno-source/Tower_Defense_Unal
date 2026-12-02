/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public class Aspirante extends Defensor{

    public Aspirante(int slot) {
        super("Aspirante",50, 50, 10,3,new int[]{250},slot);
    }
 
    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
       return new Aspirante(slot);
    }
    
}
