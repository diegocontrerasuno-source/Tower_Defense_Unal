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
public class AntidisturbiosGas extends Enemigo{

    public AntidisturbiosGas(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Unidad Antidistubios con Gas",50, 50, 5, posLinea, posX, Velocidad.RAPIDO, Faccion.ESMAD,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosGas1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosGas2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosGas3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new AntidisturbiosGas(posLinea,posX,id,ventana); 
    }
}
