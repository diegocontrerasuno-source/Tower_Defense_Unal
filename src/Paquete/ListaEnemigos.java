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
    ANTIDISTURBIOSESCUDO(new AntidisturbiosEscudo(-1,-1,-1,null)),ANTIDISTURBIOSCARRO(new AntidisturbiosCarro(-1,-1,-1,null)),UNIMINUTERO(new Uniminutero(-1,-1,-1,null)),
    CHATGPT(new ChatGPT(-1,-1,-1,null)), CLAUDE(new Claude(-1,-1,-1,null)), TURBAY(new Turbay(-1,-1,-1,null)), GROK(new Grok(-1,-1,-1,null)), GUERRILLERO(new Guerrillero(-1,-1,-1,null)),
    INDIGENA(new Indigena(-1,-1,-1,null)), ABELARDO(new Abelardo(-1,-1,-1,null)), MILITAR(new Militar(-1,-1,-1,null)), ESTUDIANTEGOMELO(new EstudianteGomelo(-1,-1,-1,null))
    ;
    
    private final Enemigo enemigo;

    private ListaEnemigos(Enemigo enemigo) {
        this.enemigo = enemigo;
    }
    public Enemigo getClaseEnemigo() {
        return enemigo;
    }
}
