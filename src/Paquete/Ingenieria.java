/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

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
    }
    //Metodos
    
}
