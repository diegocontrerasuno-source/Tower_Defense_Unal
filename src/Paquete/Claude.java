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
public class Claude extends Enemigo{
    public Claude(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Claude IA",50, 50, 70, posLinea, posX, Velocidad.REGULAR, Faccion.IA,id,ventana);
        
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/claude1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/claude2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/claude3.png")),
        };
    }

    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Claude(posLinea,posX,id,ventana); 
    }
}