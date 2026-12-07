/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public enum ListaEnemigos {
    //Al crear los enemigos de referencia usen -1 como valores 
    ANTIDISTURBIOS(new Antidisturbios(-1,-1,-1,null)), ANTIDISTURBIOSGAS(new AntidisturbiosGas(-1,-1,-1,null)), 
    ANTIDISTURBIOSESCUDO(new AntidisturbiosEscudo(-1,-1,-1,null)),ANTIDISTURBIOSCARRO(new AntidisturbiosCarro(-1,-1,-1,null)),UNIMINUTERO(new Uniminutero(-1,-1,-1,null));
    
    private final Enemigo enemigo;

    private ListaEnemigos(Enemigo enemigo) {
        this.enemigo = enemigo;
    }
    public Enemigo getClaseEnemigo() {
        return enemigo;
    }
}
