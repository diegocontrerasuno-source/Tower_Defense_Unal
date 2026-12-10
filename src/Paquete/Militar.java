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
public class Militar extends Enemigo {
    public Militar(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Militar",50, 50, 50, posLinea, posX, Velocidad.MUYLENTO, Faccion.FUERZASARMADAS,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/militar1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/militar2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/militar3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Militar(posLinea,posX,id,ventana); 
    }
    
}