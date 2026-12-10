/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;

import javax.swing.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
/**
 *
 * @author juand
 */
public class Nivel {
    //Atributos
    private String nombre;
    private int numeroLineas;
    private int vidaPuerta = 100000;
    private int totalSpawns;
    private int numeroSpawns;
    private int dinero = 100000;
    private int bufferDefensas = 1;
    private Linea[] lineas;
    private ListaEnemigos[] poolEnemigos;
    private Edificio[] edificios = new Edificio[10];
    private Defensor[] defensas = new Defensor[15];
    private Random random = new Random();
    private boolean finSpawn = false;
    private boolean finNivel = false;
    private VentanaPrincipal ventana;
    
    //Constructor
    public Nivel(String nombre, int numeroLineas, int vidaPuerta, ListaEnemigos[] poolEnemigos, int totalSpawns, MenuPrincipal _menu) {
        ventana = new VentanaPrincipal(numeroLineas,this, _menu);
        ventana.setVisible(true);
        ventana.cambiarLabelDinero(dinero);
        ventana.cambiarLabelVida(vidaPuerta);
        this.totalSpawns = totalSpawns;
        this.nombre = nombre;
        this.numeroLineas = numeroLineas;
        this.vidaPuerta = vidaPuerta;
        this.poolEnemigos = poolEnemigos;
        lineas = new Linea[numeroLineas];
        switch(numeroLineas) {
            case 1:
                lineas[0] = new Linea(3,numeroLineas,poolEnemigos,ventana);
                break;
            case 2:
                lineas[0] = new Linea(2,numeroLineas,poolEnemigos,ventana);
                lineas[1] = new Linea(4,numeroLineas,poolEnemigos,ventana);
                break;
            case 3:
                lineas[0] = new Linea(2,numeroLineas,poolEnemigos,ventana);
                lineas[1] = new Linea(3,numeroLineas,poolEnemigos,ventana);
                lineas[2] = new Linea(4,numeroLineas,poolEnemigos,ventana);
                break;
            case 4:
                lineas[0] = new Linea(1,numeroLineas,poolEnemigos,ventana);
                lineas[1] = new Linea(2,numeroLineas,poolEnemigos,ventana);
                lineas[2] = new Linea(4,numeroLineas,poolEnemigos,ventana);
                lineas[3] = new Linea(5,numeroLineas,poolEnemigos,ventana);
                break;
            case 5:
                lineas[0] = new Linea(1,numeroLineas,poolEnemigos,ventana);
                lineas[1] = new Linea(2,numeroLineas,poolEnemigos,ventana);
                lineas[2] = new Linea(3,numeroLineas,poolEnemigos,ventana);
                lineas[3] = new Linea(4,numeroLineas,poolEnemigos,ventana);
                lineas[4] = new Linea(5,numeroLineas,poolEnemigos,ventana);
                break;
        }
        
        this.jugar();
    }
   
    //Metodos
    //aqui meti una forma de llamar metodos extra que no exisitia
    private void jugar() {
        Timer extrasEnemigos = new Timer();
        TimerTask accionExtras = new TimerTask() {
            @Override
            public void run() {
                for (Linea l : lineas) {
                    if (l != null) {
                        l.ejecutarMetodosExtraEnemigos();
            }
        }
    }
};
extrasEnemigos.schedule(accionExtras, 3000, 4000);
    
        Timer contadorTicksMovimiento = new Timer();
        TimerTask accionTicks = new TimerTask() {
            @Override
            public void run() {
               for (Linea l:lineas) {
                   l.moverEnemigos();
               }
            }
            
        };
        contadorTicksMovimiento.schedule(accionTicks, 0, 16);
        
        Timer refrescar = new Timer();
        TimerTask refrescarPos = new TimerTask() {
            @Override
            public void run() {
               for (Linea l:lineas) {
                   l.refrescarPosLineas();
               }
            }
            
        };
        refrescar.schedule(refrescarPos, 100);
        Timer contadorSpawn = new Timer();
        TimerTask spawns = new TimerTask() {
            @Override
            public void run() {
               spawn();
            }
        };
        contadorSpawn.schedule(spawns, 10000, 3000);
        
        Timer sprites = new Timer();
        TimerTask ciclarSprites = new TimerTask() {
            @Override
            public void run() {
               for (Linea l:lineas) {
                   l.spritesEnemigos();
               }
            }
            
        };
        sprites.schedule(ciclarSprites, 5000, 1000);
        
        Timer ingresos = new Timer();
        TimerTask darDinero = new TimerTask() {
            @Override
            public void run() {
                dinero +=200;
                ventana.cambiarLabelDinero(dinero);
            } 
        };
        ingresos.schedule(darDinero, 4000, 4000);
        
        Timer ataqueEnemigos = new Timer();
        TimerTask asaltar = new TimerTask() {
            @Override
            public void run() {
                for(Linea l:lineas) {
                    l.enemigosAtacar();
                }
            }
        };
        ataqueEnemigos.schedule(asaltar, 0, 2000);
        TimerTask devolverSprite = new TimerTask() {
            @Override
            public void run() {
                for(Linea l:lineas) {
                    l.enemigosDevolverSprite();
                }
            }
            
        };
        ataqueEnemigos.schedule(devolverSprite, 0,2020);
        
        Timer ataqueDefensas = new Timer();
        TimerTask defender = new TimerTask() {
            @Override
            public void run() {
                if(bufferDefensas==21) {
                    bufferDefensas = 1;
                }
                for(Defensor d:defensas) {
                    if(d != null) {
                        if(d.defender(bufferDefensas)){
                            if(d.slot<3 && d.slot>=0) {
                                for(Linea l:lineas) {
                                    if(l.getNumeroIndividual()==1) {
                                        if(!(l.getEnemigos().isEmpty())) {
                                        l.ataqueDefensor(d.ataque,d.numeroObjetivos);
                                        spritesAtaqueDefensa(d.slot);
                                        }
                                    }
                                }
                            }else if(d.slot<6) {
                                for(Linea l:lineas) {
                                    if(l.getNumeroIndividual()==2) {
                                        if(!(l.getEnemigos().isEmpty())) {
                                        l.ataqueDefensor(d.ataque,d.numeroObjetivos);
                                        spritesAtaqueDefensa(d.slot);
                                        }
                                    }
                                }
                            }else if(d.slot<9) {
                                for(Linea l:lineas) {
                                    if(l.getNumeroIndividual()==3) {
                                        if(!(l.getEnemigos().isEmpty())) {
                                        l.ataqueDefensor(d.ataque,d.numeroObjetivos);
                                        spritesAtaqueDefensa(d.slot);
                                        }
                                    }
                                }
                            }else if(d.slot<12) {
                                for(Linea l:lineas) {
                                    if(l.getNumeroIndividual()==4) {
                                        if(!(l.getEnemigos().isEmpty())) {
                                        l.ataqueDefensor(d.ataque,d.numeroObjetivos);
                                        spritesAtaqueDefensa(d.slot);
                                        }
                                    }
                                }
                            }else if(d.slot<15) {
                                for(Linea l:lineas) {
                                    if(l.getNumeroIndividual()==5) {
                                        if(!(l.getEnemigos().isEmpty())) {
                                        l.ataqueDefensor(d.ataque,d.numeroObjetivos);
                                        spritesAtaqueDefensa(d.slot);
                                        }
                                    }
                                }
                            }
                        }
                    } 
                }
                bufferDefensas++;
            }
        };
        ataqueDefensas.schedule(defender, 0, 1000);
    }
    public void ataqueAPuerta(int dano) {
        vidaPuerta -= dano;
        if(vidaPuerta<0) {
            vidaPuerta = 0;
            ventana.dispose();
        }
        ventana.cambiarLabelVida(vidaPuerta);
    }
    private void spritesAtaqueDefensa(int indice) {
        Timer tiempoAnimacion = new Timer();
        TimerTask sprite1 = new TimerTask(){
            @Override
            public void run() {
                ventana.cambiarSpriteDefensa(indice, defensas[indice].getSprites(1));
            }
        
        };
        TimerTask sprite2 = new TimerTask(){
            @Override
            public void run() {
                ventana.cambiarSpriteDefensa(indice, defensas[indice].getSprites(2));
            }
        
        };
        TimerTask sprite3 = new TimerTask(){
            @Override
            public void run() {
                ventana.cambiarSpriteDefensa(indice, defensas[indice].getSprites(0));
            }
        
        };
        tiempoAnimacion.schedule(sprite1, 1);
        tiempoAnimacion.schedule(sprite2, 71);
        tiempoAnimacion.schedule(sprite3, 121);
    }
    private void spawn() {
        if(numeroSpawns < totalSpawns) {
            lineas[random.nextInt(numeroLineas)].spawnearEnemigos();
            numeroSpawns +=1;
        }

    }
    
    public void crearEdificio(int indice, Facultad facultad) {
        switch(facultad) {
            case INGENIERIA: 
                edificios[indice] = new Ingenieria(indice);
                ventana.cambiarSpriteEdificio(indice, edificios[indice].getSprite());
                break;
            case MEDICINA:
                edificios[indice] = new Medicina(indice);
                ventana.cambiarSpriteEdificio(indice, edificios[indice].getSprite());
            default:
                break;
        }
    }
    public void borrarEdificio(int indice) {
        edificios[indice] = null; 
    }
    public void crearDefensa(int indice,Defensor defensa) {
        defensas[indice] = defensa;
    }
    //Getters y setters
    public int getVidaPuerta() {
        return vidaPuerta;
    }

    public void setVidaPuerta(int vidaPuerta) {
        this.vidaPuerta = vidaPuerta;
    }

    public Linea[] getLineas() {
        return lineas;
    }

    public void setLineas(Linea[] lineas) {
        this.lineas = lineas;
    }

    public int getNumeroLineas() {
        return numeroLineas;
    }

    public void setNumeroLineas(int numeroLineas) {
        this.numeroLineas = numeroLineas;
    }

    public int getDinero() {
        return dinero;
    }

    public void setDinero(int dinero) {
        this.dinero = dinero;
    }
    
    public void quitarDinero(int dinero) {
        this.dinero = this.dinero-dinero;
        ventana.cambiarLabelDinero(this.dinero);
    }

    public Edificio getEdificio(int indice) {
        return edificios[indice];
    }

    public Defensor[] getDefensas() {
        return defensas;
    }

    public void setDefensas(Defensor[] defensas) {
        this.defensas = defensas;
    }

    public java.util.List<Enemigo> getEnemigos() {
        java.util.List<Enemigo> todos = new java.util.ArrayList<>();
        if (this.lineas != null) {
           for (Linea l : this.lineas) {
                if (l != null && l.getEnemigos() != null) {
                    todos.addAll(l.getEnemigos());
            }
        }
    }
    return todos;
}
    
}
