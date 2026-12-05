/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public class Antidisturbios extends Enemigo{

    public Antidisturbios(int posLinea, int posX, int id,VentanaPrincipal ventana) {
        super("Unidad Antidisturbios",50, 50, 20, posLinea, posX, Velocidad.REGULAR, Faccion.ESMAD,id,ventana);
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
