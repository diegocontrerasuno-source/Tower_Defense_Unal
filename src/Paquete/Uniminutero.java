/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

import javax.swing.ImageIcon;

/**
 *
 * @author ASUS
 */
public class Uniminutero extends Enemigo {
    
    public Uniminutero(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Uniminutero",50, 50, 10, posLinea, posX, Velocidad.REGULAR, Faccion.URIVAL,id,ventana);
    
    this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/Uniminutero1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/Uniminutero2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/UniminuteroAtacar.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/UniminuteroCurar.png"))
        };
    }
    private boolean curando = false;

    @Override
    public void ciclarSprite() {
        if (!curando) {
            super.ciclarSprite();
    }
}

    @Override
    public void metodosExtra() {
        for (Enemigo e : ventana.getEnemigos()) {
            if (e != null
                    && e != this
                    && e.getVida() > 0
                    && e.getVida() < e.getVidaMax()) {

                e.curar(5);
                curando = true;
                ventana.spriteEnemigo(id, sprites, 3);

                new java.util.Timer().schedule(new java.util.TimerTask() {
                    @Override
                    public void run() {
                        curando = false;
                        ventana.spriteEnemigo(id, sprites, 0);
                    }
                }, 600);
                break;
        }
    }
}

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new Uniminutero(posLinea,posX,id,ventana); 
    }
}

