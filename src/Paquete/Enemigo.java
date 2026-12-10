/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Paquete;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.util.List;
/**
 *
 * @author juand
 */
public abstract class Enemigo {
    //Atributos
    protected String nombre;
    protected int vidaMax;
    protected int vida;
    protected int ataque;
    protected int posLinea;
    protected double posX;
    protected int id;
    protected int spriteActual = 0;
    protected int sobreSlotDefensa = -1;
    protected boolean tocaMoverse = true;
    protected boolean refrescados = false;
    protected Velocidad velocidad;
    protected Faccion faccion;
    protected VentanaPrincipal ventana;
    
    ImageIcon sprites[] = {
    new ImageIcon(getClass().getResource("/Sprites/Enemigos/Default/SpriteDefault1.png")), //moverse1
    new ImageIcon(getClass().getResource("/Sprites/Enemigos/Default/SpriteDefault2.png")), //moverse2   
    new ImageIcon(getClass().getResource("/Sprites/Enemigos/Default/SpriteDefault3.png")), //atacar
    };
    //constructor
    public Enemigo(String nombre, int vidaMax, int vida, int ataque, int posLinea, int posX, Velocidad velocidad, Faccion faccion, int id,VentanaPrincipal ventana) {    
        this.vidaMax = vidaMax;
        this.vida = vida;
        this.ataque = ataque;
        this.posLinea = posLinea;
        this.posX = posX;
        this.velocidad = velocidad;
        this.faccion = faccion;
        this.id = id;
        this.ventana = ventana;
        this.nombre = nombre;
    }

    //Metodos
    public abstract Enemigo crearEnemigo(int posLinea, int posX, int id, VentanaPrincipal ventana);
    public void atacar() {
        if(sobreSlotDefensa != -1) {
            if (ventana.getDefensas()[sobreSlotDefensa] != null) {
            if(ventana.getDefensas()[sobreSlotDefensa].perderVida(ataque)) {
                    ventana.borrarDefensa(sobreSlotDefensa);
            }
            spriteActual = 2;
            ventana.spriteEnemigo(id, sprites, 2);
            }
        }else{
            ventana.ataqueAPuerta(ataque);
            
            spriteActual = 2;
            ventana.spriteEnemigo(id, sprites, 2);
        }
    }
    public void moverse() {
        tocaMoverse = true;
        sobreSlotDefensa = -1;
        
        if(posX<360){
            if(posX>239) {
                sobreSlotDefensa = (posLinea*3)-1;
            }else if(posX>119) {
                sobreSlotDefensa = (posLinea*3)-2;
            }else if(posX>1) {
                sobreSlotDefensa = (posLinea*3)-3;
            }else {
                posX = 0;
                tocaMoverse = false;
            }
        }
        if(sobreSlotDefensa != -1) {
            if(ventana.getDefensas()[sobreSlotDefensa]!= null) {
                tocaMoverse = false;
            }
        }
        if(tocaMoverse) {      
        switch(velocidad) {
            case MUYLENTO:
                posX-=0.3; //0.3 61s
                break;
            case LENTO:
                posX-=0.4; //0.4 46s
                break;
            case REGULAR:
                posX-=0.5; //0.5 37s
                break;
            case RAPIDO:
                posX-=0.7;  //0.7  27s
                break;
            case MUYRAPIDO:
                posX-=1.1;  //1.1  18s
                break;
        }
        ventana.moverEnemigo(id, posX);
        }   
    }
    public void refrescarSprite() {
        if(!refrescados) {
        for(int i=0;i<sprites.length;i++) {
            Image imagen = sprites[i].getImage().getScaledInstance(300, 123,Image.SCALE_DEFAULT);
            sprites[i] = new ImageIcon(imagen); 
        }
        refrescados = true;
        }
    }
    public void ciclarSprite() {
        if(posX>0 && tocaMoverse == true) {
        switch (spriteActual) {
            case 0:
                spriteActual = 1;
                ventana.spriteEnemigo(id, sprites, spriteActual);
                break;
            case 1:
                spriteActual = 0;
                ventana.spriteEnemigo(id, sprites, spriteActual);
                break;
            default:
                break;
        }
        }
    }
    
    public abstract void metodosExtra();
public boolean perderVida(int dano) {
    vida -= dano;
    refrescarBarraVida();
    return (vida < 1);
}
    
    protected void refrescarBarraVida() {
    if (ventana != null) {
        ventana.actualizarBarraVidaEnemigo(id, vida, vidaMax);
    }
}
    //getters y setters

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
    refrescarBarraVida();
}

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getPosLinea() {
        return posLinea;
    }

    public void setPosLinea(int posLinea) {
        this.posLinea = posLinea;
    }

    public double getPosX() {
        return posX;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public Velocidad getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(Velocidad velocidad) {
        this.velocidad = velocidad;
    }

    public Faccion getFaccion() {
        return faccion;
    }

    public void setFaccion(Faccion faccion) {
        this.faccion = faccion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSobreSlotDefensa() {
        return sobreSlotDefensa;
    }

    public void setSobreSlotDefensa(int sobreSlotDefensa) {
        this.sobreSlotDefensa = sobreSlotDefensa;
    }

    public boolean isTocaMoverse() {
        return tocaMoverse;
    }

    public void setTocaMoverse(boolean tocaMoverse) {
        this.tocaMoverse = tocaMoverse;
    }
    //esto es pal uniminutero me toca ponerlo aca si algo
    public void curar(int cantidad) {
        if (cantidad <= 0 || vida <= 0) {
            return;
    }
    vida = Math.min(vida + cantidad, vidaMax);
    refrescarBarraVida();
}
    
}
