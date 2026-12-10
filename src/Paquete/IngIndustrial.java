/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

import javax.swing.ImageIcon;

/**
 *
 * @author juand
 */
public class IngIndustrial extends Defensor{

    public IngIndustrial(int slot) {
        super("Ingeniero Industrial", 50, 50, 20,3,new int[]{300,1000,2000}, slot, Facultad.INGENIERIA);
        
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new IngIndustrial(slot);
    }
    
}
