/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Paquete;

/**
 *
 * @author juand
 */
public enum ListaDefensas {
    //Al crear el objeto de referencia el slot siempre es -1 (menos uno)
    ASPIRANTE(new Aspirante(-1)),INGSISTEMAS(new IngSistemas(-1)),INGINDUSTRIAL(new IngIndustrial(-1)), INGELECTRONICO(new IngElectronico(-1)), INGCIVIL(new IngCivil(-1)), INGELECTRICO(new IngElectrico(-1)), INGQUIMICO(new IngQuimico(-1)),
    MEDICO(new Medico(-1)), VETERINARIO(new Veterinario(-1));
    
    private final Defensor defensor;
    
    private ListaDefensas(Defensor defensor) {
        this.defensor = defensor;
    }
    
    public Defensor getClaseDefensor() {
        return defensor;
    }
}
