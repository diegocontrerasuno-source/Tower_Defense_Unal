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
public class EstudianteGomelo extends Enemigo {
    public EstudianteGomelo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
        super("Estudiante Gomelo",60, 60, 20, posLinea, posX, Velocidad.RAPIDO, Faccion.URIVAL,id,ventana);
        this.sprites = new ImageIcon[]{
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/estudiantegomelo1.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/estudiantegomelo2.png")),
            new ImageIcon(getClass().getResource("/Sprites/Enemigos/UniversidadesEnemigas/estudiantegomelo3.png")),
        };
    }
                

     @Override
    public void metodosExtra() {
        
    }
    
    @Override
    public Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana) {
       return new EstudianteGomelo(posLinea,posX,id,ventana); 
    }
    
}
