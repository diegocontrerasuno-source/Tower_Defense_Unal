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
public abstract class Defensor {
    //Atributos
    protected int vidaMax;
    protected int vida;
    protected int ataque;
    protected int nivelDefensa = 1;
    protected int[] slot; 
    protected Facultad facultad;
    protected String especialidad = "no";
    ImageIcon sprites[] = {
    new ImageIcon(getClass().getResource("/Sprites/Defensas/Default/DefensaDefaultQuieto.png")), //Quieto
    new ImageIcon(getClass().getResource("/Sprites/Enemigos/Default/DefensaDefaultDefender1.png")), //Defender1   
    new ImageIcon(getClass().getResource("/Sprites/Enemigos/Default/DefensaDefaultDefender2.png")), //Defender2
    };
    
    //Constructor

    public Defensor(int vidaMax, int vida, int ataque, int[] slot, Facultad facultad) {
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.slot = slot;
        this.facultad = facultad;
    }
    //constructor para el aspiraten basicamente
    public Defensor(int vidaMax, int vida, int ataque, int[] slot) {
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.slot = slot;
    }
    //Metodos
    public void defender() {
    }
    public abstract void mejorar();
    public abstract void metodosExtra();
    
    //Getters y Setters

    public int getVidaMax() {
        return vidaMax;
    }

    public void setVidaMax(int vidaMax) {
        this.vidaMax = vidaMax;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }
    
    public int[] getSlot() {
        return slot;
    }

    public void setSlot(int[] slot) {
        this.slot = slot;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    public int getNivelDefensa() {
        return nivelDefensa;
    }

    public void setNivelDefensa(int nivelDefensa) {
        this.nivelDefensa = nivelDefensa;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public ImageIcon[] getSprites() {
        return sprites;
    }

    public void setSprites(ImageIcon[] sprites) {
        this.sprites = sprites;
    }
    
    
    
}
