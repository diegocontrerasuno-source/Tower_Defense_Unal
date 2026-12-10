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
public class IngSistemas extends Defensor{
    public IngSistemas(int slot) {
        super("Ingeniero de Sistemas", 50, 50, 20,3,new int[]{600,2000,5000} ,slot, Facultad.INGENIERIA);
        this.sprites = new ImageIcon[] {
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingsistemas1.png")), //Quieto
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingsistemas2.png")), //Defender1   
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingsistemas2.png")), //Defender2
        };
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new IngSistemas(slot);
    }
    
}
