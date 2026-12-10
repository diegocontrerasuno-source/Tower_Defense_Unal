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
public class Medicina extends Edificio {
    public Medicina(int numeroSlot) {
        super(numeroSlot, Facultad.MEDICINA, new String[]{"medicina","veterinaria",},new int[]{3000,2500});
        
        ImageIcon[] spritesAsignados = {
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Medicina/edificiomedicina.png")),
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Medicina/edificiomedicina.png"))
        };
            
        super.spritesEspecialidades = spritesAsignados;
    }
    //Metodos
    @Override
    public ListaDefensas[] defensasPorEspecialidad(int indice) {
        switch(indice){
            case 0: 
                ListaDefensas[] d = {ListaDefensas.MEDICO,ListaDefensas.VETERINARIO};
                return d;
            default:
                return null;
        }
    }

    @Override
    public int numeroPorEspecialidad(int indice) {
        switch(indice){
            case 0:
                return 2;
            default:
                return 0;
        }
    }
    
}
