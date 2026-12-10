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
public class AntidisturbiosEscudo extends Enemigo{

    public AntidisturbiosEscudo(int posLinea, int posX,int id,VentanaPrincipal ventana) {
        super("Unidad Antidistubios con Escudo",150, 150, 10, posLinea, posX, Velocidad.LENTO, Faccion.ESMAD,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosEscudo1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosEscudo2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Antidisturbios/AntidisturbiosEscudo3.png")),
        };
    }

  
    @Override
    public void metodosExtra() {
     
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new AntidisturbiosEscudo(posLinea,posX,id,ventana); 
    }
}
