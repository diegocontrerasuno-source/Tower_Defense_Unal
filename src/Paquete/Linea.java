/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/**
 *
 * @author juand
 */
public class Linea {
    //Atributos
    private static int ids = 0;
    private int numeroIndividual;
    private int numeroTotal;
    private int posXLinea;
    private ListaEnemigos[] poolEnemigos;
    private Random random = new Random();
    private List<ListaEnemigos> todosLosEnemigos = List.of(ListaEnemigos.values());
    private List<Enemigo> enemigos = new CopyOnWriteArrayList<>();
    private List<Defensor> defensas = new CopyOnWriteArrayList<>();
    private VentanaPrincipal ventana;
    
    //constructor
    public Linea(int numeroIndividual, int numeroTotal, ListaEnemigos[] poolEnemigos,VentanaPrincipal ventana) {
        this.numeroIndividual = numeroIndividual;
        this.numeroTotal = numeroTotal;
        this.poolEnemigos = poolEnemigos;
        this.ventana = ventana;
    }
    
    //Metodos 
    public void refrescarPosLineas() {
        posXLinea = ventana.getXLineas();
    }
    public void spawnearEnemigos() {
        ListaEnemigos enemigoSeleccionado = poolEnemigos[random.nextInt(poolEnemigos.length)];
        ids++;
        for(ListaEnemigos l:todosLosEnemigos) {
            if(l.getClaseEnemigo().getClass()==enemigoSeleccionado.getClaseEnemigo().getClass()) {
                enemigos.add(l.getClaseEnemigo().crearEnemigo(numeroIndividual, posXLinea, ids, ventana));
                System.out.println("Spawn "+l.getClaseEnemigo().nombre+", linea "+numeroIndividual);
                ventana.crearEnemigo(numeroIndividual, ids);
            }
        }
    }
    public void enemigosAtacar() {
        for(Enemigo e:enemigos) {
            if(e.tocaMoverse == false) {
                e.atacar();
            }
        }
    }
    //tmabien para ejecutar los metodos extra (esto es lo que llama el timer del nivel)
    public void ejecutarMetodosExtraEnemigos() {
    for (Enemigo e : enemigos) {
        if (e != null && e.getVida() > 0) {
            e.metodosExtra();
        }
    }
}
    public void enemigosDevolverSprite() {
        for(Enemigo e:enemigos) {
            if(e.spriteActual == 2) {
                ventana.spriteEnemigo(e.id, e.sprites, 0);
            }
        }
    }
    public void moverEnemigos() {
        for(Enemigo e:enemigos) {
            e.moverse();
        }
    }
    public void spritesEnemigos() {
        for(Enemigo e:enemigos) {
            e.refrescarSprite();
            e.ciclarSprite();
        }
    }
    public void ataqueDefensor(int ataque,int objetivos) {
        double pos = 100000;
        if(!enemigos.isEmpty()) {
            pos= enemigos.getFirst().getPosX();
        }
        for(Enemigo e:enemigos) {
            if (e.getPosX()<pos) {
                pos = e.posX;
            }
        }
        for(Enemigo e:enemigos) {
            if (e.getPosX()==pos) {
                if(e.perderVida(ataque)) {
                    eliminarEnemigo(e.getId());
                    ventana.borrarEnemigo(e.getId());
                }
            }
        }
        
    }
    public void eliminarEnemigo(int id) {
        for(Enemigo e:enemigos) {
            if(e.getId()==id) {
                enemigos.remove(e);
                System.out.println("Enemigo abajo id:"+e.getId()+", dist:"+e.getPosX());
            }
        }
        
    }
    
    //Getters y Setters

    public List<Enemigo> getEnemigos() {
        return enemigos;
    }

    public void setEnemigos(List<Enemigo> enemigos) {
        this.enemigos = enemigos;
    }

    public int getNumeroIndividual() {
        return numeroIndividual;
    }

    public void setNumeroIndividual(int numeroIndividual) {
        this.numeroIndividual = numeroIndividual;
    }

    
    
    
}
