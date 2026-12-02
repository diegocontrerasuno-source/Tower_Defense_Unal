/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public class IngSistemas extends Defensor{

    public IngSistemas(int slot) {
        super("Ingeniero de Sistemas", 50, 50, 40,3,new int[]{600,2000,5000} ,slot, Facultad.INGENIERIA);
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new IngSistemas(slot);
    }
    
}
