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
public class Grok extends Enemigo {
    public Grok(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Grok",40, 40, 30, posLinea, posX, Velocidad.REGULAR, Faccion.IA,id,ventana);
        
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/grok1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/grok2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/grok3.png")),
        };
    }

    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Grok(posLinea,posX,id,ventana); 
    }
}
