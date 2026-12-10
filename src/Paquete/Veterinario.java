/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

/**
 *
 * @author Usuario
 */
public class Veterinario extends Defensor {
    public Veterinario(int slot) {
        super("Veterinario", 80, 80, 20,4,new int[]{600,2000,5000} ,slot, Facultad.MEDICINA);
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new Veterinario(slot);
    }
}
