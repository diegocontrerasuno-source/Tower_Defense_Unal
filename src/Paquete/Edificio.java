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
    protected int numeroSlot;
    protected int numeroEspecialidad = -1;
    protected Facultad facultad;
    protected String[] especialidades;
    protected int[] preciosEspecialidades;
    protected ImageIcon sprite = new ImageIcon(getClass().getResource("/Sprites/Edificios/Default/EdificioDefault.png"));
    protected ImageIcon spritesEspecialidades[];
    
    //Constructor
    public Edificio(int numeroSlot, Facultad facultad,String[] especialidades, int[] preciosEspecialidades) {
        this.numeroSlot = numeroSlot;
        this.facultad = facultad;
        this.especialidades = especialidades;
        this.preciosEspecialidades = preciosEspecialidades;
    }
    public abstract ListaDefensas[] defensasPorEspecialidad(int indice);
    public abstract int numeroPorEspecialidad(int indice);
    public int getNumeroSlot() {
        return numeroSlot;
    }

    public ImageIcon getSprite() {
        return sprite;
    }

    public String[] getEspecialidades() {
        return especialidades;
    }
    public String getEspecialidad(int indice) {
        return especialidades[indice];
    }
    public void setEspecialidades(String[] especialidades) {
        this.especialidades = especialidades;
    }

    public int[] getPreciosEspecialidades() {
        return preciosEspecialidades;
    }

    public void setPreciosEspecialidades(int[] preciosEspecialidades) {
        this.preciosEspecialidades = preciosEspecialidades;
    }

    public int getNumeroEspecialidad() {
        return numeroEspecialidad;
    }

    public void setNumeroEspecialidad(int numeroEspecialidad) {
        this.numeroEspecialidad = numeroEspecialidad;
    }

    public ImageIcon[] getSpritesEspecialidades() {
        return spritesEspecialidades;
    }

    public void setSpritesEspecialidades(ImageIcon[] spritesEspecialidades) {
        this.spritesEspecialidades = spritesEspecialidades;
    }
    
}
    
