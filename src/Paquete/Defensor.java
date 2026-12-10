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
    protected int nivelDefensa = 0;
    protected int slot;
    protected int segundosAtaque; //Segundos que tarda en atacar del 1 al 20
    protected int numeroObjetivos = 1;
    protected int[] costosNivel;
    protected Facultad facultad;
    protected String nombre;
    ImageIcon sprites[] = {
    new ImageIcon(getClass().getResource("/Sprites/Defensas/Default/DefensaDefaultQuieto.png")), //Quieto
    new ImageIcon(getClass().getResource("/Sprites/Defensas/Default/DefensaDefaultDefender1.png")), //Defender1   
    new ImageIcon(getClass().getResource("/Sprites/Defensas/Default/DefensaDefaultDefender2.png")), //Defender2
    };
    
    //Constructor

    public Defensor(String nombre, int vidaMax, int vida, int ataque,int segundosAtaque,int[] costosNivel, int slot, Facultad facultad) {
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.slot = slot;
        this.facultad = facultad;
        this.nombre = nombre;
        this.costosNivel = costosNivel;
        this.segundosAtaque = segundosAtaque;
        
    }
    //constructor para el aspiraten basicamente
    public Defensor(String nombre,int vidaMax, int vida, int ataque,int segundosAtaque,int[] costosNivel, int slot) {
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.slot = slot;
        this.nombre = nombre;
        this.costosNivel = costosNivel;
        this.segundosAtaque = segundosAtaque;
    }
    //Metodos
    public boolean defender(int buffer) {
        return (buffer%segundosAtaque==0);
    }
    public void mejorar() {
        ataque = ataque+ataque/2;
        vidaMax = vidaMax+vidaMax/2;
        vida = vida+vidaMax/2;
        
        System.out.println(nombre+" en slot #"+slot+" mejorado");
        nivelDefensa += 1;
    }
    public abstract Defensor crearDefensa(int slot);
    public abstract void metodosExtra();
    
    public boolean perderVida(int dano) {
        vida -=dano;
        return (vida<1);
    }
    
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
    
    public int getSlot() {
        return slot;
    }

    public void setSlot(int slot) {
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

    public ImageIcon[] getSprites() {
        return sprites;
    }
    public ImageIcon getSprites(int indice) {
        return sprites[indice];
    }
    
    public void setSprites(ImageIcon[] sprites) {
        this.sprites = sprites;
    }

    public int[] getCostosNivel() {
        return costosNivel;
    }

    public void setCostosNivel(int[] costosNivel) {
        this.costosNivel = costosNivel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumeroObjetivos() {
        return numeroObjetivos;
    }

    public void setNumeroObjetivos(int numeroObjetivos) {
        this.numeroObjetivos = numeroObjetivos;
    }
    
    
    
}
