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
public class Abelardo extends Enemigo{
    public Abelardo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Sr de la espriella",70, 70, 60, posLinea, posX, Velocidad.REGULAR, Faccion.FUERZASARMADAS,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/abelardo1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/abelardo2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/FuerzasArmadas/abelardo3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Abelardo(posLinea,posX,id,ventana); 
    }
    
    
}
