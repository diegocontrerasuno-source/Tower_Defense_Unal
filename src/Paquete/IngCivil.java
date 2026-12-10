/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

import javax.swing.ImageIcon;

/**
 *
 * @author Usuario
 */
public class IngCivil extends Defensor{
    public IngCivil(int slot) {
        super("Ingeniero Civil", 30, 30, 40,2,new int[]{600,2000,5000} ,slot, Facultad.INGENIERIA);
        this.sprites = new ImageIcon[] {
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingcivil1.png")), //Quieto
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingcivil2.png")), //Defender1   
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingcivil3.png")), //Defender2
        };
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new IngCivil(slot);
    }
    
}
