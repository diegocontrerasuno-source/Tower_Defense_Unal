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
public class IngElectronico extends Defensor{
    public IngElectronico(int slot) {
        super("Ingeniero Electronico", 30, 30, 40,2,new int[]{600,2000,5000} ,slot, Facultad.INGENIERIA);
        this.sprites = new ImageIcon[] {
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingelectronico1.png")), //Quieto
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingelectronico2.png")), //Defender1   
        new ImageIcon(getClass().getResource("/Sprites/Defensas/Ingenieria/ingelectronico3.png")), //Defender2
        };
    }

    @Override
    public void metodosExtra() {
        
    }

    @Override
    public Defensor crearDefensa(int slot) {
        return new IngElectronico(slot);
    }
    
}
