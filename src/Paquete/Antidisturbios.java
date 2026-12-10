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
public class Antidisturbios extends Enemigo{

    public Antidisturbios(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Unidad Antidisturbios",50, 50, 20, posLinea, posX, Velocidad.REGULAR, Faccion.ESMAD,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/Antidisturbios1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/Antidisturbios2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/Antidisturbios3.png")),
        };
    }

    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Antidisturbios(posLinea,posX,id,ventana); 
    }
}
