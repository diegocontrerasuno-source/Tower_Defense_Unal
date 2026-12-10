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
public class Guerrillero extends Enemigo{
    public Guerrillero(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Guerrillero",50, 50, 35, posLinea, posX, Velocidad.REGULAR, Faccion.FUERZASARMADAS,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/guerrillero1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/guerrillero2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/guerrillero3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Guerrillero(posLinea,posX,id,ventana); 
    }
    
}