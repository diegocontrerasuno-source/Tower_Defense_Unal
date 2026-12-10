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
public class ChatGPT extends Enemigo {
    public ChatGPT(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("IA ChatGPT",30, 30, 100, posLinea, posX, Velocidad.LENTO, Faccion.IA,id,ventana);
        
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/chatgpt1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/chatgpt2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/EnemigosIA/chatgpt3.png")),
        };
    }

    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new ChatGPT(posLinea,posX,id,ventana); 
    }
}

   
