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
public abstract class Edificio {
    //Atributos
    private int numeroSlot;
    private Facultad facultad;
    private int numeroEspecialidad = 0;
    ImageIcon sprite = new ImageIcon(getClass().getResource("/Sprites/Edificios/Default/EdificioDefault.png"));
    
    //Constructor
    public Edificio(int numeroSlot, Facultad facultad) {
        this.numeroSlot = numeroSlot;
        this.facultad = facultad;
    }
    
}
    
