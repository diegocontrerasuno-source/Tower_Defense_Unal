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
public class Turbay extends Enemigo {
    public Turbay(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Turbay",40, 40, 40, posLinea, posX, Velocidad.RAPIDO, Faccion.IA,id,ventana);
        
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/turbay1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/turbay2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/turbay3.png")),
        };
    }

    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Turbay(posLinea,posX,id,ventana); 
    }
}
