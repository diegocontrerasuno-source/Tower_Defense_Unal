/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;
import javax.swing.ImageIcon;
import java.awt.Image;
/**
 *
 * @author ASUS
 */
public class AntidisturbiosCarro extends Enemigo {
    
    public AntidisturbiosCarro(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Carro Antidisturbios",100, 100, 25, posLinea, posX, Velocidad.MUYLENTO, Faccion.ESMAD,id,ventana);
    
    this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Carro/SpriteCarro1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Carro/SpriteCarro2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/Carro/SpriteCarroAtaque.png"))
        };
    }
    
    @Override
    public void metodosExtra() {
        //No tiene
    }

    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new AntidisturbiosCarro(posLinea,posX,id,ventana); 
    }
}

