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
public class Indigena extends Enemigo {
    public Indigena(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Indigena",40, 40, 5, posLinea, posX, Velocidad.MUYRAPIDO, Faccion.FUERZASARMADAS,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/indigena1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/indigena2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/indigena3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Indigena(posLinea,posX,id,ventana); 
    }
    
}
