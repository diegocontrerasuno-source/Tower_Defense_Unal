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
public class Ingenieria extends Edificio{
    //Atributos
    //Constructor
    public Ingenieria(int numeroSlot) {
        super(numeroSlot, Facultad.INGENIERIA, new String[]{"sistemas y industrial","electrica y electronica","mecanica y mecatronica",
            "civil y agricola","quimica y ambiental"},new int[]{1000,2500,3000,2000,1500});
        
        ImageIcon[] spritesAsignados = {
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Ingenieria/edificioSistemas.png")),
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Ingenieria/edificioElectronica.png")),
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Ingenieria/edificioCivil.png")),
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Ingenieria/edificioCivil.png")),
            new ImageIcon(getClass().getResource("/Sprites/Edificios/Ingenieria/edificioQuimica.png"))};
        super.spritesEspecialidades = spritesAsignados;
    }
    //Metodos
    @Override
    public ListaDefensas[] defensasPorEspecialidad(int indice) {
        switch(indice){
            case 0: 
                ListaDefensas[] d = {ListaDefensas.INGINDUSTRIAL,ListaDefensas.INGSISTEMAS};
                return d;
            case 1:
                ListaDefensas[] f = {ListaDefensas.INGELECTRONICO, ListaDefensas.INGELECTRICO};
                return f;
            case 3:
                ListaDefensas[] i = {ListaDefensas.INGCIVIL};
                return i;
            case 4:
                ListaDefensas[] j = {ListaDefensas.INGQUIMICO};
                return j;
            default:
                return null;
        }
    }

    @Override
    public int numeroPorEspecialidad(int indice) {
        switch(indice){
            case 0:
                return 2;
            case 1:
                return 2;
            case 3:
                return 1;
            case 4:
                return 1;
            default:
                return 0;
        }
    }
    
}
