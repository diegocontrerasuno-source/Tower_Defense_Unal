/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Paquete;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Image;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JProgressBar;

/**
 *
 * @author juand
 */
public class VentanaPrincipal extends javax.swing.JFrame {
    //Atributos
    private static int numeroLineas;
    private static Nivel nivel;
    private int[] progresoEdificio = new int[10];
    private List<JLabel> enemigos = new CopyOnWriteArrayList<>();
    private List<ListaDefensas> defensasDisponibles = new CopyOnWriteArrayList<>();
    private final java.util.Map<Integer, javax.swing.JProgressBar> barrasVidaEnemigos = new java.util.concurrent.ConcurrentHashMap<>();
    private static MenuPrincipal menu;
    
    //El resto
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal(int _numeroLineas, Nivel _nivel, MenuPrincipal _menu) {
        menu = _menu;
        numeroLineas = _numeroLineas;
        nivel = _nivel;
        initComponents();
        this.setExtendedState(MAXIMIZED_BOTH);
        this.validate();
        this.setResizable(false);
        defensasDisponibles.add(ListaDefensas.ASPIRANTE);
        switch(numeroLineas) {
            case 1:
                SlotLinea1.removeAll();
                SlotLinea2.removeAll();
                SlotLinea4.removeAll();
                SlotLinea5.removeAll();
                
                SlotLinea1.setBackground(Color.red);
                SlotLinea2.setBackground(Color.red);
                SlotLinea4.setBackground(Color.red);
                SlotLinea5.setBackground(Color.red);
                
                break;
            case 2:
                SlotLinea1.removeAll();
                SlotLinea3.removeAll();
                SlotLinea5.removeAll();
                
                SlotLinea1.setBackground(Color.red);
                SlotLinea3.setBackground(Color.red);
                SlotLinea5.setBackground(Color.red);
                break;
            case 3:
                SlotLinea1.removeAll();
                SlotLinea5.removeAll();
                
                SlotLinea1.setBackground(Color.red);
                SlotLinea5.setBackground(Color.red);
                break;
            case 4:
                SlotLinea3.removeAll();
                
                SlotLinea3.setBackground(Color.red);
                break;
            case 5:
                break;
            default:
                break;
        }
        
    }
    public void ataqueAPuerta(int dano){
        nivel.ataqueAPuerta(dano);
    }
    public void crearEnemigo(int slot, int id) {
        JLabel e = new JLabel();
        e.setBounds(SlotLinea1.getWidth(), 0, 300, 123);
        e.setName(""+id);
        //Descomentar abajo para poner hitbox
        //e.setBorder(BorderFactory.createLineBorder(Color.BLUE,3));
        //la barra de vida brop -daniel
        enemigos.add(e);
        JProgressBar barra = new JProgressBar(0, 100);
            barra.setValue(100);
            barra.setBounds(e.getX() + 75, 0, 150, 10);
            barra.setForeground(new Color(220, 40, 40));
            barra.setBackground(new Color(40, 40, 40));
            barra.setBorderPainted(true);
            barra.setStringPainted(false);
                barrasVidaEnemigos.put(id, barra);
        switch(slot) {
            case 1:
                SlotLinea1.add(e);
                SlotLinea1.add(barra);
                break;
            case 2:
                SlotLinea2.add(e);
                SlotLinea2.add(barra);
                break;
            case 3:
                SlotLinea3.add(e);
                SlotLinea3.add(barra);
                break;
            case 4:
                SlotLinea4.add(e);
                SlotLinea4.add(barra);
                break;
            case 5:
                SlotLinea5.add(e);
                SlotLinea5.add(barra);
                break;
        }
        PanelCentro.repaint();
    }
    public void moverEnemigo(int id, double x) {
       for (JLabel e:enemigos) {
           if (e.getName().equals(""+id)) {
               e.setLocation((int)Math.round(x), e.getY());
               JProgressBar barra = barrasVidaEnemigos.get(id);
                if (barra != null) {
                    barra.setLocation((int) Math.round(x) + 75, 0);
                    }
               }
           }
    }
    public void borrarEnemigo(int id) {
       for (JLabel e:enemigos) {
           if (e.getName().equals(""+id)) {
               e.setIcon(null);
               JProgressBar barra = barrasVidaEnemigos.remove(id);
                    if (barra != null && barra.getParent() != null) {
                        barra.getParent().remove(barra);
                    }
               enemigos.remove(enemigos.indexOf(e));
               SlotLinea1.revalidate();
               SlotLinea1.repaint();
               SlotLinea2.revalidate();
               SlotLinea2.repaint();
               SlotLinea3.revalidate();
               SlotLinea3.repaint();
               SlotLinea4.revalidate();
               SlotLinea4.repaint();
               SlotLinea5.revalidate();
               SlotLinea5.repaint();
               }
           }
    }
    public void spriteEnemigo(int id, ImageIcon[] sprites,int spriteNuevo) {
       for (JLabel e:enemigos) {
           if (e.getName().equals(""+id)) {
               e.setIcon(sprites[spriteNuevo]);
               
               }
           }
    }
    public void actualizarBarraVidaEnemigo(int id, int vidaActual, int vidaMax) {
    JProgressBar barra = barrasVidaEnemigos.get(id);
    if (barra != null && vidaMax > 0) {
        barra.setMaximum(vidaMax);
        barra.setValue(Math.max(0, Math.min(vidaActual, vidaMax)));
    }
}
    
    public void cargarBotonesEdificios(int caso, int numeroBotones, int indice,String[] textos) {
        PanelDentroScroll.removeAll();
        PanelDentroScroll.setLayout(new GridLayout(0,1,5,5));
        PanelScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        for (int i = 1; i <= numeroBotones; i++) {
            JButton boton = new JButton("Opción " + i);
            boton.setPreferredSize(new java.awt.Dimension(0, 50));
            boton.setText(textos[i-1]);
            final int numeroBoton = i; 
            boton.addActionListener(e -> {
                System.out.println("boton: " + numeroBoton);
                botonEdificioPresionado(caso,numeroBoton,indice);
            });
            PanelDentroScroll.add(boton);
        }
        if (progresoEdificio[indice]!=0) {
            JButton borrar = new JButton();
            borrar.addActionListener(e -> {
                System.out.println("boton: borrar");
                borrarEdificio(indice,caso);
            });
            borrar.setPreferredSize(new java.awt.Dimension(0, 50));
            borrar.setText("Eliminar");
            borrar.setBackground(Color.red);
            PanelDentroScroll.add(borrar);
        }
        PanelDentroScroll.revalidate();
        PanelDentroScroll.repaint();
    }
    public void limpiarBotones() {
        LabelSprite.setIcon(null);
        PanelDentroScroll.removeAll();
        PanelDentroScroll.revalidate();
        PanelDentroScroll.repaint();
    }
    public void decidirQueHaceBotonEdificio(int indice) {
        switch(progresoEdificio[indice]) {
            case 0:
                String[] textos = {
                    "Construir Facultad de Ingenieria - "+Facultad.INGENIERIA.getPrecio(),
                    "Construir Facultad de Medicina - "+Facultad.MEDICINA.getPrecio(),
                    "Construir Facultad de Ciencias - "+Facultad.CIENCIAS.getPrecio(),
                    "Construir Facultad de Humanas - "+Facultad.HUMANAS.getPrecio(),
                    " Construir Facultad de Artes - "+Facultad.ARTES.getPrecio()};
                cargarBotonesEdificios(0,5,indice,textos);
                cambiarLabelSprite("/Sprites/Edificios/Default/LoteObra.png");
                break;
            case 1:
                int numEspecialidades = nivel.getEdificio(indice).getEspecialidades().length;
                String[] nombres = nivel.getEdificio(indice).getEspecialidades();
                int[] precios = nivel.getEdificio(indice).getPreciosEspecialidades();
                String[] textos2 = new String[numEspecialidades];
                for (int i=0;i<numEspecialidades;i++) {
                    textos2[i] = nombres[i]+" - "+precios[i];
                }
                cargarBotonesEdificios(1,numEspecialidades,indice,textos2);
                cambiarLabelSprite(nivel.getEdificio(indice).getSprite());
                break;

            case 2:
                String[] textos3 = {"Facultad de Ingenieria: "+nivel.getEdificio(indice).getEspecialidad(nivel.getEdificio(indice).getNumeroEspecialidad()),
                "Nivel Maximo"};
                cargarBotonesEdificios(2,2,indice,textos3);
                cambiarLabelSprite(nivel.getEdificio(indice).getSpritesEspecialidades()[nivel.getEdificio(indice).getNumeroEspecialidad()]);
                break;
            default:
                break;
        }
    }
    public void botonEdificioPresionado(int caso, int boton,int indice) {
        switch(caso) {
            case 0: //Para nueva facultad
                switch(boton) {
                    case 1: //ingenieria
                        if(nivel.getDinero()>=Facultad.INGENIERIA.getPrecio()) {
                           nivel.quitarDinero(Facultad.INGENIERIA.getPrecio());
                           nivel.crearEdificio(indice, Facultad.INGENIERIA);
                           progresoEdificio[indice] = 1;
                           limpiarBotones();
                        }
                        break; 
                    case 2: //medicina
                        if(nivel.getDinero()>=Facultad.MEDICINA.getPrecio()) {
                           nivel.quitarDinero(Facultad.MEDICINA.getPrecio());
                           nivel.crearEdificio(indice, Facultad.MEDICINA);
                           progresoEdificio[indice] = 1;
                           limpiarBotones();
                        }
                        break;
                    case 3: //ciencias
                        if(nivel.getDinero()>=Facultad.CIENCIAS.getPrecio()) {
                           nivel.quitarDinero(Facultad.CIENCIAS.getPrecio());
                           nivel.crearEdificio(indice, Facultad.CIENCIAS);
                           progresoEdificio[indice] = 1;
                           limpiarBotones();
                        }
                        break;
                    case 4: //humanas
                        if(nivel.getDinero()>=Facultad.HUMANAS.getPrecio()) {
                           nivel.quitarDinero(Facultad.HUMANAS.getPrecio());
                           nivel.crearEdificio(indice, Facultad.HUMANAS);
                           progresoEdificio[indice] = 1;
                           limpiarBotones();
                        }
                        break;
                    case 5: //artes
                        if(nivel.getDinero()>=Facultad.ARTES.getPrecio()) {
                           nivel.quitarDinero(Facultad.ARTES.getPrecio());
                           nivel.crearEdificio(indice, Facultad.ARTES);
                           progresoEdificio[indice] = 1;
                           limpiarBotones();
                        }
                        break;
            }
                break;
            case 1: //Para Especialidad
                if(nivel.getDinero()>=nivel.getEdificio(indice).getPreciosEspecialidades()[boton-1]) {
                           nivel.quitarDinero(nivel.getEdificio(indice).getPreciosEspecialidades()[boton-1]);
                           progresoEdificio[indice] = 2;
                           nivel.getEdificio(indice).setNumeroEspecialidad(boton-1);
                           cambiarSpriteEdificio(indice,nivel.getEdificio(indice).getSpritesEspecialidades()[nivel.getEdificio(indice).getNumeroEspecialidad()]);
                           ListaDefensas[] nuevasDefensas = nivel.getEdificio(indice).defensasPorEspecialidad(boton-1);
                           for(int i=0;i<nivel.getEdificio(indice).numeroPorEspecialidad(boton-1);i++) {
                               if(!(defensasDisponibles.contains(nuevasDefensas[i]))){
                                   defensasDisponibles.add(nuevasDefensas[i]);
                               }
                           }           
                 limpiarBotones();
                }
                
                
                break;
            case 2: //Para EdificioCompleto
                //Nose poner flavour luego cuando halla tiempo xdddd q no se me olvide
            default:
                break;
        }
    }
    public void borrarEdificio(int indice,int caso) {
        if(caso==2){
            int cont = 0;
            for(int i=0;i<10;i++) {
                if(nivel.getEdificio(i)!=null) {
                if(nivel.getEdificio(i).getClass()==nivel.getEdificio(indice).getClass()) {
                    if(nivel.getEdificio(i).getNumeroEspecialidad()==nivel.getEdificio(indice).getNumeroEspecialidad()) {
                        cont++;
                    }
                }
                }
            }
            if(cont<2) {
                ListaDefensas[] defensasQuitar = nivel.getEdificio(indice).defensasPorEspecialidad(nivel.getEdificio(indice).getNumeroEspecialidad());
                if(defensasQuitar !=null){
                for(int i=0;i<defensasQuitar.length;i++) {
                    if(defensasDisponibles.contains(defensasQuitar[i])){
                        defensasDisponibles.remove(defensasQuitar[i]);
                    }
                }
                }
            }
        }
       nivel.borrarEdificio(indice);
       progresoEdificio[indice] = 0;
       cambiarSpriteEdificio(indice,new ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png")));
       limpiarBotones();
    }
    public void cargarBotonesDefensas(int caso, int numeroBotones, int indice,String[] textos) {
        PanelDentroScroll.removeAll();
        PanelDentroScroll.setLayout(new GridLayout(0,1,5,5));
        PanelScroll.getVerticalScrollBar().setUnitIncrement(16);
        
        if(caso!=0) {
           JButton botonVida = new JButton();
            botonVida.setPreferredSize(new java.awt.Dimension(0, 50));
            int porcentaje = nivel.getDefensas()[indice].vida/nivel.getDefensas()[indice].vidaMax*100;
            botonVida.setText("Vida "+nivel.getDefensas()[indice].nombre+": "+porcentaje+"%");
            botonVida.addActionListener(e -> {
                System.out.println("boton vida");
                botonVida.setText("Vida "+nivel.getDefensas()[indice].nombre+": "+porcentaje+"%");
            });
            PanelDentroScroll.add(botonVida); 
        }
        
        for (int i = 1; i <= numeroBotones; i++) {
            JButton boton = new JButton("Opción " + i);
            boton.setPreferredSize(new java.awt.Dimension(0, 50));
            boton.setText(textos[i-1]);
            final int numeroBoton = i; 
            boton.addActionListener(e -> {
                System.out.println("boton: " + numeroBoton);
                botonDefensaPresionado(caso,numeroBoton,indice);
            });
            PanelDentroScroll.add(boton);
        }
        if (caso!=0) {
            JButton borrar = new JButton();
            borrar.addActionListener(e -> {
                System.out.println("boton: borrar");
                borrarDefensa(indice);
            });
            borrar.setPreferredSize(new java.awt.Dimension(0, 50));
            borrar.setText("Eliminar");
            borrar.setBackground(Color.red);
            PanelDentroScroll.add(borrar);
        }
        PanelDentroScroll.revalidate();
        PanelDentroScroll.repaint();
    }
    public void decidirQueHaceBotonDefensa(int indice) {
        if(nivel.getDefensas()[indice]==null) {
            String[] textos = new String[defensasDisponibles.size()];
            for (int i=0;i<defensasDisponibles.size();i++) {
                textos[i] = defensasDisponibles.get(i).getClaseDefensor().getNombre()+" - "+
                            defensasDisponibles.get(i).getClaseDefensor().getCostosNivel()[0];
            }
            cargarBotonesDefensas(0,defensasDisponibles.size(),indice,textos);
            cambiarLabelSprite("/Sprites/Defensas/Default/jobAplication.png");
        }else if(nivel.getDefensas()[indice].nivelDefensa<3 && nivel.getDefensas()[indice].facultad !=null){
            String[] textos2 = {"Mejorar: "+nivel.getDefensas()[indice].costosNivel[nivel.getDefensas()[indice].nivelDefensa]};
            cargarBotonesDefensas(1,1,indice,textos2);
            cambiarLabelSprite(nivel.getDefensas()[indice].getSprites(0));
        }else{
            String[] textos3 = {"Nivel Maximo"};
            cargarBotonesDefensas(2,1,indice,textos3);
            cambiarLabelSprite(nivel.getDefensas()[indice].getSprites(0));
        }
        
    }
    public void botonDefensaPresionado(int caso, int boton,int indice) {
        if(caso == 0) {
            if(nivel.getDinero() >= defensasDisponibles.get(boton-1).getClaseDefensor().getCostosNivel()[0]) {
                nivel.quitarDinero(defensasDisponibles.get(boton-1).getClaseDefensor().getCostosNivel()[0]);
                Defensor d = defensasDisponibles.get(boton-1).getClaseDefensor().crearDefensa(indice);
                d.nivelDefensa += 1;
                nivel.crearDefensa(indice,d);
                cambiarSpriteDefensa(indice,d.getSprites(0));
                limpiarBotones();
            }
        }else if(caso == 1){
            if(boton == 1){
                if(nivel.getDinero()>=nivel.getDefensas()[indice].costosNivel[nivel.getDefensas()[indice].nivelDefensa]){
                    nivel.quitarDinero(nivel.getDefensas()[indice].costosNivel[nivel.getDefensas()[indice].nivelDefensa]);
                    nivel.getDefensas()[indice].mejorar();
                    limpiarBotones();
                }    
            }
        }
        
    }
    public void borrarDefensa(int indice){
        nivel.getDefensas()[indice]=null;
        cambiarSpriteDefensa(indice,null);
        limpiarBotones();
    }
    public void cambiarSpriteDefensa(int indice, ImageIcon _imagen) {
        ImageIcon imagen;
        if(_imagen !=null){
            Image cambiada = _imagen.getImage().getScaledInstance(SlotDefensa1.getWidth(), SlotDefensa1.getHeight(), Image.SCALE_DEFAULT);
            imagen = new ImageIcon(cambiada);
        }else{
            imagen = null;
        }
        switch(indice) {
            case 0:
                SlotDefensa1.setIcon(imagen);
                break;
            case 1:
                SlotDefensa2.setIcon(imagen);
                break;
            case 2:
                SlotDefensa3.setIcon(imagen);
                break;
            case 3:
                SlotDefensa4.setIcon(imagen);
                break;
            case 4:
                SlotDefensa5.setIcon(imagen);
                break;
            case 5:
                SlotDefensa6.setIcon(imagen);
                break;
            case 6:
                SlotDefensa7.setIcon(imagen);
                break;
            case 7:
                SlotDefensa8.setIcon(imagen);
                break;
            case 8:
                SlotDefensa9.setIcon(imagen);
                break;
            case 9:
                SlotDefensa10.setIcon(imagen);
                break;
            case 10:
                SlotDefensa11.setIcon(imagen);
                break;
            case 11:
                SlotDefensa12.setIcon(imagen);
                break;
            case 12:
                SlotDefensa13.setIcon(imagen);
                break;
            case 13:
                SlotDefensa14.setIcon(imagen);
                break;
            case 14:
                SlotDefensa15.setIcon(imagen);
                break;
        }
    }
    public void cambiarLabelSprite(String url) {
        LabelSprite.setIcon(new ImageIcon(getClass().getResource(url)));
        LabelSprite.setPreferredSize(new Dimension(0,0));
        LabelSprite.revalidate();
        LabelSprite.repaint();
    }
    public void cambiarLabelSprite(ImageIcon imagen) {
        LabelSprite.setIcon(imagen);
        LabelSprite.setPreferredSize(new Dimension(0,0));
        LabelSprite.revalidate();
        LabelSprite.repaint();
    }
    public void cambiarSpriteEdificio(int indice,ImageIcon imagen) {
        switch(indice) {
            case 0:
                BotonInterior1.setIcon(imagen);
                break;
            case 1:
                BotonInterior2.setIcon(imagen);
                break;
            case 2:
                BotonInterior3.setIcon(imagen);
                break;
            case 3:
                BotonInterior4.setIcon(imagen);
                break;
            case 4:
                BotonInterior5.setIcon(imagen);
                break;
            case 5:
                BotonInterior6.setIcon(imagen);
                break;
            case 6:
                BotonInterior7.setIcon(imagen);
                break;
            case 7:
                BotonInterior8.setIcon(imagen);
                break;
            case 8:
                BotonInterior9.setIcon(imagen);
                break;
            case 9:
                BotonInterior10.setIcon(imagen);
                break;
        }
    }
    public void cambiarLabelDinero(int valor) {
        LabelDinero.setText("Dinero: "+valor);
    }
    public int getXLineas() {
        return SlotLinea1.getWidth();
    }
    public int getYLineas() {
        return SlotLinea1.getHeight();
    }
    public Defensor[] getDefensas() {
        return nivel.getDefensas();
    } 
    public java.util.List<Enemigo> getEnemigos() {
    return nivel != null ? nivel.getEnemigos() : java.util.Collections.emptyList();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        PanelCentro = new javax.swing.JPanel();
        Puerta = new javax.swing.JPanel();
        SlotLinea1 = new javax.swing.JPanel();
        SlotDefensa1 = new javax.swing.JButton();
        SlotDefensa2 = new javax.swing.JButton();
        SlotDefensa3 = new javax.swing.JButton();
        SlotLinea2 = new javax.swing.JPanel();
        SlotDefensa4 = new javax.swing.JButton();
        SlotDefensa5 = new javax.swing.JButton();
        SlotDefensa6 = new javax.swing.JButton();
        SlotLinea3 = new javax.swing.JPanel();
        SlotDefensa7 = new javax.swing.JButton();
        SlotDefensa8 = new javax.swing.JButton();
        SlotDefensa9 = new javax.swing.JButton();
        SlotLinea4 = new javax.swing.JPanel();
        SlotDefensa10 = new javax.swing.JButton();
        SlotDefensa11 = new javax.swing.JButton();
        SlotDefensa12 = new javax.swing.JButton();
        SlotLinea5 = new javax.swing.JPanel();
        SlotDefensa13 = new javax.swing.JButton();
        SlotDefensa14 = new javax.swing.JButton();
        SlotDefensa15 = new javax.swing.JButton();
        PanelSuperior = new javax.swing.JPanel();
        PanelScroll = new javax.swing.JScrollPane();
        PanelDentroScroll = new javax.swing.JPanel();
        BotonCerrar = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        PanelLabel = new javax.swing.JPanel();
        LabelSprite = new javax.swing.JLabel();
        PanelDatos = new javax.swing.JPanel();
        BarraVida = new javax.swing.JProgressBar();
        LabelDinero = new javax.swing.JLabel();
        LabelPlaceholder = new javax.swing.JLabel();
        LineaInterior1 = new javax.swing.JPanel();
        BotonInterior1 = new javax.swing.JButton();
        BotonInterior2 = new javax.swing.JButton();
        LineaInterior2 = new javax.swing.JPanel();
        BotonInterior3 = new javax.swing.JButton();
        BotonInterior4 = new javax.swing.JButton();
        LineaInterior3 = new javax.swing.JPanel();
        BotonInterior5 = new javax.swing.JButton();
        BotonInterior6 = new javax.swing.JButton();
        LineaInterior4 = new javax.swing.JPanel();
        BotonInterior7 = new javax.swing.JButton();
        BotonInterior8 = new javax.swing.JButton();
        LineaInterior5 = new javax.swing.JPanel();
        BotonInterior9 = new javax.swing.JButton();
        BotonInterior10 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("UNAL-TD");
        setBounds(new java.awt.Rectangle(0, 0, 0, 0));
        setUndecorated(true);

        PanelCentro.setBackground(new java.awt.Color(153, 153, 153));
        PanelCentro.setLayout(new java.awt.GridBagLayout());

        Puerta.setBackground(new java.awt.Color(0, 0, 0));
        Puerta.setPreferredSize(new java.awt.Dimension(0, 0));

        javax.swing.GroupLayout PuertaLayout = new javax.swing.GroupLayout(Puerta);
        Puerta.setLayout(PuertaLayout);
        PuertaLayout.setHorizontalGroup(
            PuertaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 125, Short.MAX_VALUE)
        );
        PuertaLayout.setVerticalGroup(
            PuertaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 812, Short.MAX_VALUE)
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridheight = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.1;
        PanelCentro.add(Puerta, gridBagConstraints);

        SlotLinea1.setBackground(new java.awt.Color(111, 78, 55));
        SlotLinea1.setPreferredSize(new java.awt.Dimension(0, 0));
        SlotLinea1.setLayout(null);

        SlotDefensa1.setBorder(null);
        SlotDefensa1.setBorderPainted(false);
        SlotDefensa1.setContentAreaFilled(false);
        SlotDefensa1.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa1.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa1.addActionListener(this::SlotDefensa1ActionPerformed);
        SlotLinea1.add(SlotDefensa1);
        SlotDefensa1.setBounds(0, 0, 123, 123);

        SlotDefensa2.setBorder(null);
        SlotDefensa2.setBorderPainted(false);
        SlotDefensa2.setContentAreaFilled(false);
        SlotDefensa2.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa2.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa2.addActionListener(this::SlotDefensa2ActionPerformed);
        SlotLinea1.add(SlotDefensa2);
        SlotDefensa2.setBounds(120, 0, 123, 123);

        SlotDefensa3.setBorder(null);
        SlotDefensa3.setBorderPainted(false);
        SlotDefensa3.setContentAreaFilled(false);
        SlotDefensa3.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa3.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa3.addActionListener(this::SlotDefensa3ActionPerformed);
        SlotLinea1.add(SlotDefensa3);
        SlotDefensa3.setBounds(240, 0, 123, 123);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 150;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weightx = 0.9;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 5, 0);
        PanelCentro.add(SlotLinea1, gridBagConstraints);

        SlotLinea2.setBackground(new java.awt.Color(161, 130, 98));
        SlotLinea2.setPreferredSize(new java.awt.Dimension(0, 0));
        SlotLinea2.setLayout(null);

        SlotDefensa4.setBorder(null);
        SlotDefensa4.setBorderPainted(false);
        SlotDefensa4.setContentAreaFilled(false);
        SlotDefensa4.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa4.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa4.addActionListener(this::SlotDefensa4ActionPerformed);
        SlotLinea2.add(SlotDefensa4);
        SlotDefensa4.setBounds(0, 0, 123, 123);

        SlotDefensa5.setBorder(null);
        SlotDefensa5.setBorderPainted(false);
        SlotDefensa5.setContentAreaFilled(false);
        SlotDefensa5.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa5.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa5.addActionListener(this::SlotDefensa5ActionPerformed);
        SlotLinea2.add(SlotDefensa5);
        SlotDefensa5.setBounds(120, 0, 123, 123);

        SlotDefensa6.setBorder(null);
        SlotDefensa6.setBorderPainted(false);
        SlotDefensa6.setContentAreaFilled(false);
        SlotDefensa6.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa6.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa6.addActionListener(this::SlotDefensa6ActionPerformed);
        SlotLinea2.add(SlotDefensa6);
        SlotDefensa6.setBounds(240, 0, 123, 123);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 150;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(SlotLinea2, gridBagConstraints);

        SlotLinea3.setBackground(new java.awt.Color(111, 78, 55));
        SlotLinea3.setPreferredSize(new java.awt.Dimension(0, 0));
        SlotLinea3.setLayout(null);

        SlotDefensa7.setBorder(null);
        SlotDefensa7.setBorderPainted(false);
        SlotDefensa7.setContentAreaFilled(false);
        SlotDefensa7.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa7.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa7.addActionListener(this::SlotDefensa7ActionPerformed);
        SlotLinea3.add(SlotDefensa7);
        SlotDefensa7.setBounds(0, 0, 123, 123);

        SlotDefensa8.setBorder(null);
        SlotDefensa8.setBorderPainted(false);
        SlotDefensa8.setContentAreaFilled(false);
        SlotDefensa8.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa8.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa8.addActionListener(this::SlotDefensa8ActionPerformed);
        SlotLinea3.add(SlotDefensa8);
        SlotDefensa8.setBounds(120, 0, 123, 123);

        SlotDefensa9.setBorder(null);
        SlotDefensa9.setBorderPainted(false);
        SlotDefensa9.setContentAreaFilled(false);
        SlotDefensa9.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa9.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa9.addActionListener(this::SlotDefensa9ActionPerformed);
        SlotLinea3.add(SlotDefensa9);
        SlotDefensa9.setBounds(240, 0, 123, 123);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 150;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(SlotLinea3, gridBagConstraints);

        SlotLinea4.setBackground(new java.awt.Color(161, 130, 98));
        SlotLinea4.setLayout(null);

        SlotDefensa10.setBorder(null);
        SlotDefensa10.setBorderPainted(false);
        SlotDefensa10.setContentAreaFilled(false);
        SlotDefensa10.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa10.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa10.addActionListener(this::SlotDefensa10ActionPerformed);
        SlotLinea4.add(SlotDefensa10);
        SlotDefensa10.setBounds(0, 0, 123, 123);

        SlotDefensa11.setBorder(null);
        SlotDefensa11.setBorderPainted(false);
        SlotDefensa11.setContentAreaFilled(false);
        SlotDefensa11.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa11.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa11.addActionListener(this::SlotDefensa11ActionPerformed);
        SlotLinea4.add(SlotDefensa11);
        SlotDefensa11.setBounds(120, 0, 123, 123);

        SlotDefensa12.setBorder(null);
        SlotDefensa12.setBorderPainted(false);
        SlotDefensa12.setContentAreaFilled(false);
        SlotDefensa12.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa12.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa12.addActionListener(this::SlotDefensa12ActionPerformed);
        SlotLinea4.add(SlotDefensa12);
        SlotDefensa12.setBounds(240, 0, 123, 123);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 150;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(SlotLinea4, gridBagConstraints);

        SlotLinea5.setBackground(new java.awt.Color(111, 78, 55));
        SlotLinea5.setLayout(null);

        SlotDefensa13.setBorder(null);
        SlotDefensa13.setBorderPainted(false);
        SlotDefensa13.setContentAreaFilled(false);
        SlotDefensa13.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa13.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa13.addActionListener(this::SlotDefensa13ActionPerformed);
        SlotLinea5.add(SlotDefensa13);
        SlotDefensa13.setBounds(0, 0, 123, 123);

        SlotDefensa14.setBorder(null);
        SlotDefensa14.setBorderPainted(false);
        SlotDefensa14.setContentAreaFilled(false);
        SlotDefensa14.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa14.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa14.addActionListener(this::SlotDefensa14ActionPerformed);
        SlotLinea5.add(SlotDefensa14);
        SlotDefensa14.setBounds(120, 0, 123, 123);

        SlotDefensa15.setBorder(null);
        SlotDefensa15.setBorderPainted(false);
        SlotDefensa15.setContentAreaFilled(false);
        SlotDefensa15.setMinimumSize(new java.awt.Dimension(123, 123));
        SlotDefensa15.setPreferredSize(new java.awt.Dimension(123, 123));
        SlotDefensa15.addActionListener(this::SlotDefensa15ActionPerformed);
        SlotLinea5.add(SlotDefensa15);
        SlotDefensa15.setBounds(240, 0, 123, 123);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 150;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weighty = 0.2;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        PanelCentro.add(SlotLinea5, gridBagConstraints);

        PanelSuperior.setBackground(new java.awt.Color(0, 153, 153));
        PanelSuperior.setPreferredSize(new java.awt.Dimension(0, 0));
        PanelSuperior.setLayout(new java.awt.GridBagLayout());

        PanelScroll.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        PanelScroll.setPreferredSize(new java.awt.Dimension(0, 0));

        PanelDentroScroll.setLayout(new java.awt.GridLayout(2, 0));
        PanelScroll.setViewportView(PanelDentroScroll);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.4;
        gridBagConstraints.weighty = 0.8;
        PanelSuperior.add(PanelScroll, gridBagConstraints);

        BotonCerrar.setText("X");
        BotonCerrar.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonCerrar.addActionListener(this::BotonCerrarActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.1;
        gridBagConstraints.weighty = 0.1;
        PanelSuperior.add(BotonCerrar, gridBagConstraints);

        jLabel10.setText("jLabel10");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.weightx = 0.3;
        PanelSuperior.add(jLabel10, gridBagConstraints);

        PanelLabel.setPreferredSize(new java.awt.Dimension(0, 0));
        PanelLabel.setLayout(new java.awt.BorderLayout());

        LabelSprite.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LabelSprite.setToolTipText("");
        LabelSprite.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        LabelSprite.setOpaque(true);
        PanelLabel.add(LabelSprite, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.2;
        PanelSuperior.add(PanelLabel, gridBagConstraints);

        PanelDatos.setLayout(new java.awt.GridLayout(3, 0));

        BarraVida.setToolTipText("");
        BarraVida.setPreferredSize(new java.awt.Dimension(0, 0));
        PanelDatos.add(BarraVida);

        LabelDinero.setText("Dinero: 0");
        LabelDinero.setPreferredSize(new java.awt.Dimension(0, 0));
        PanelDatos.add(LabelDinero);

        LabelPlaceholder.setText("jLabel3");
        LabelPlaceholder.setPreferredSize(new java.awt.Dimension(0, 0));
        PanelDatos.add(LabelPlaceholder);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.3;
        PanelSuperior.add(PanelDatos, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 495;
        gridBagConstraints.ipady = 45;
        gridBagConstraints.weighty = 0.4;
        PanelCentro.add(PanelSuperior, gridBagConstraints);

        LineaInterior1.setBackground(new java.awt.Color(0, 204, 51));
        LineaInterior1.setPreferredSize(new java.awt.Dimension(0, 0));
        LineaInterior1.setLayout(new java.awt.GridLayout(0, 2));

        BotonInterior1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior1.setBorder(null);
        BotonInterior1.setBorderPainted(false);
        BotonInterior1.setContentAreaFilled(false);
        BotonInterior1.setDoubleBuffered(true);
        BotonInterior1.setFocusCycleRoot(true);
        BotonInterior1.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior1.addActionListener(this::BotonInterior1ActionPerformed);
        LineaInterior1.add(BotonInterior1);

        BotonInterior2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior2.setBorderPainted(false);
        BotonInterior2.setContentAreaFilled(false);
        BotonInterior2.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior2.addActionListener(this::BotonInterior2ActionPerformed);
        LineaInterior1.add(BotonInterior2);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.4;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 5, 0);
        PanelCentro.add(LineaInterior1, gridBagConstraints);

        LineaInterior2.setBackground(new java.awt.Color(0, 204, 51));
        LineaInterior2.setLayout(new java.awt.GridLayout(0, 2));

        BotonInterior3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior3.setBorderPainted(false);
        BotonInterior3.setContentAreaFilled(false);
        BotonInterior3.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior3.addActionListener(this::BotonInterior3ActionPerformed);
        LineaInterior2.add(BotonInterior3);

        BotonInterior4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior4.setBorderPainted(false);
        BotonInterior4.setContentAreaFilled(false);
        BotonInterior4.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior4.addActionListener(this::BotonInterior4ActionPerformed);
        LineaInterior2.add(BotonInterior4);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(LineaInterior2, gridBagConstraints);

        LineaInterior3.setBackground(new java.awt.Color(0, 204, 51));
        LineaInterior3.setLayout(new java.awt.GridLayout(0, 2));

        BotonInterior5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior5.setBorderPainted(false);
        BotonInterior5.setContentAreaFilled(false);
        BotonInterior5.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior5.addActionListener(this::BotonInterior5ActionPerformed);
        LineaInterior3.add(BotonInterior5);

        BotonInterior6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior6.setBorderPainted(false);
        BotonInterior6.setContentAreaFilled(false);
        BotonInterior6.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior6.addActionListener(this::BotonInterior6ActionPerformed);
        LineaInterior3.add(BotonInterior6);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(LineaInterior3, gridBagConstraints);

        LineaInterior4.setBackground(new java.awt.Color(0, 204, 51));
        LineaInterior4.setLayout(new java.awt.GridLayout(0, 2));

        BotonInterior7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior7.setBorderPainted(false);
        BotonInterior7.setContentAreaFilled(false);
        BotonInterior7.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior7.addActionListener(this::BotonInterior7ActionPerformed);
        LineaInterior4.add(BotonInterior7);

        BotonInterior8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior8.setBorderPainted(false);
        BotonInterior8.setContentAreaFilled(false);
        BotonInterior8.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior8.addActionListener(this::BotonInterior8ActionPerformed);
        LineaInterior4.add(BotonInterior8);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        PanelCentro.add(LineaInterior4, gridBagConstraints);

        LineaInterior5.setBackground(new java.awt.Color(0, 204, 51));
        LineaInterior5.setLayout(new java.awt.GridLayout(0, 2));

        BotonInterior9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior9.setBorderPainted(false);
        BotonInterior9.setContentAreaFilled(false);
        BotonInterior9.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior9.addActionListener(this::BotonInterior9ActionPerformed);
        LineaInterior5.add(BotonInterior9);

        BotonInterior10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Sprites/Edificios/Default/LoteVacio.png"))); // NOI18N
        BotonInterior10.setBorderPainted(false);
        BotonInterior10.setContentAreaFilled(false);
        BotonInterior10.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior10.addActionListener(this::BotonInterior10ActionPerformed);
        LineaInterior5.add(BotonInterior10);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 0, 0);
        PanelCentro.add(LineaInterior5, gridBagConstraints);

        getContentPane().add(PanelCentro, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BotonCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonCerrarActionPerformed
        dispose();
        menu.setVisible(true);
    }//GEN-LAST:event_BotonCerrarActionPerformed

    private void BotonInterior1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior1ActionPerformed
        decidirQueHaceBotonEdificio(0);
    }//GEN-LAST:event_BotonInterior1ActionPerformed

    private void BotonInterior3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior3ActionPerformed
        decidirQueHaceBotonEdificio(2);
    }//GEN-LAST:event_BotonInterior3ActionPerformed

    private void BotonInterior4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior4ActionPerformed
        decidirQueHaceBotonEdificio(3);
    }//GEN-LAST:event_BotonInterior4ActionPerformed

    private void BotonInterior5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior5ActionPerformed
        decidirQueHaceBotonEdificio(4);
    }//GEN-LAST:event_BotonInterior5ActionPerformed

    private void BotonInterior6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior6ActionPerformed
        decidirQueHaceBotonEdificio(5);
    }//GEN-LAST:event_BotonInterior6ActionPerformed

    private void BotonInterior7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior7ActionPerformed
        decidirQueHaceBotonEdificio(6);
    }//GEN-LAST:event_BotonInterior7ActionPerformed

    private void BotonInterior8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior8ActionPerformed
        decidirQueHaceBotonEdificio(7);
    }//GEN-LAST:event_BotonInterior8ActionPerformed

    private void BotonInterior9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior9ActionPerformed
        decidirQueHaceBotonEdificio(8);
    }//GEN-LAST:event_BotonInterior9ActionPerformed

    private void BotonInterior10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior10ActionPerformed
        decidirQueHaceBotonEdificio(9);
    }//GEN-LAST:event_BotonInterior10ActionPerformed

    private void BotonInterior2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior2ActionPerformed
        decidirQueHaceBotonEdificio(1);
    }//GEN-LAST:event_BotonInterior2ActionPerformed

    private void SlotDefensa2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa2ActionPerformed
        decidirQueHaceBotonDefensa(1);
    }//GEN-LAST:event_SlotDefensa2ActionPerformed

    private void SlotDefensa3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa3ActionPerformed
        decidirQueHaceBotonDefensa(2);
    }//GEN-LAST:event_SlotDefensa3ActionPerformed

    private void SlotDefensa4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa4ActionPerformed
        decidirQueHaceBotonDefensa(3);
    }//GEN-LAST:event_SlotDefensa4ActionPerformed

    private void SlotDefensa5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa5ActionPerformed
        decidirQueHaceBotonDefensa(4);
    }//GEN-LAST:event_SlotDefensa5ActionPerformed

    private void SlotDefensa6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa6ActionPerformed
        decidirQueHaceBotonDefensa(5);
    }//GEN-LAST:event_SlotDefensa6ActionPerformed

    private void SlotDefensa7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa7ActionPerformed
        decidirQueHaceBotonDefensa(6);
    }//GEN-LAST:event_SlotDefensa7ActionPerformed

    private void SlotDefensa8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa8ActionPerformed
        decidirQueHaceBotonDefensa(7);
    }//GEN-LAST:event_SlotDefensa8ActionPerformed

    private void SlotDefensa9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa9ActionPerformed
        decidirQueHaceBotonDefensa(8);
    }//GEN-LAST:event_SlotDefensa9ActionPerformed

    private void SlotDefensa10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa10ActionPerformed
        decidirQueHaceBotonDefensa(9);
    }//GEN-LAST:event_SlotDefensa10ActionPerformed

    private void SlotDefensa11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa11ActionPerformed
        decidirQueHaceBotonDefensa(10);
    }//GEN-LAST:event_SlotDefensa11ActionPerformed

    private void SlotDefensa12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa12ActionPerformed
        decidirQueHaceBotonDefensa(11);
    }//GEN-LAST:event_SlotDefensa12ActionPerformed

    private void SlotDefensa13ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa13ActionPerformed
        decidirQueHaceBotonDefensa(12);
    }//GEN-LAST:event_SlotDefensa13ActionPerformed

    private void SlotDefensa14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa14ActionPerformed
        decidirQueHaceBotonDefensa(13);
    }//GEN-LAST:event_SlotDefensa14ActionPerformed

    private void SlotDefensa15ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa15ActionPerformed
        decidirQueHaceBotonDefensa(14);
    }//GEN-LAST:event_SlotDefensa15ActionPerformed

    private void SlotDefensa1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SlotDefensa1ActionPerformed
        decidirQueHaceBotonDefensa(0);
    }//GEN-LAST:event_SlotDefensa1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal(numeroLineas,nivel,menu).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar BarraVida;
    private javax.swing.JButton BotonCerrar;
    private javax.swing.JButton BotonInterior1;
    private javax.swing.JButton BotonInterior10;
    private javax.swing.JButton BotonInterior2;
    private javax.swing.JButton BotonInterior3;
    private javax.swing.JButton BotonInterior4;
    private javax.swing.JButton BotonInterior5;
    private javax.swing.JButton BotonInterior6;
    private javax.swing.JButton BotonInterior7;
    private javax.swing.JButton BotonInterior8;
    private javax.swing.JButton BotonInterior9;
    private javax.swing.JLabel LabelDinero;
    private javax.swing.JLabel LabelPlaceholder;
    private javax.swing.JLabel LabelSprite;
    private javax.swing.JPanel LineaInterior1;
    private javax.swing.JPanel LineaInterior2;
    private javax.swing.JPanel LineaInterior3;
    private javax.swing.JPanel LineaInterior4;
    private javax.swing.JPanel LineaInterior5;
    private javax.swing.JPanel PanelCentro;
    private javax.swing.JPanel PanelDatos;
    private javax.swing.JPanel PanelDentroScroll;
    private javax.swing.JPanel PanelLabel;
    private javax.swing.JScrollPane PanelScroll;
    private javax.swing.JPanel PanelSuperior;
    private javax.swing.JPanel Puerta;
    private javax.swing.JButton SlotDefensa1;
    private javax.swing.JButton SlotDefensa10;
    private javax.swing.JButton SlotDefensa11;
    private javax.swing.JButton SlotDefensa12;
    private javax.swing.JButton SlotDefensa13;
    private javax.swing.JButton SlotDefensa14;
    private javax.swing.JButton SlotDefensa15;
    private javax.swing.JButton SlotDefensa2;
    private javax.swing.JButton SlotDefensa3;
    private javax.swing.JButton SlotDefensa4;
    private javax.swing.JButton SlotDefensa5;
    private javax.swing.JButton SlotDefensa6;
    private javax.swing.JButton SlotDefensa7;
    private javax.swing.JButton SlotDefensa8;
    private javax.swing.JButton SlotDefensa9;
    private javax.swing.JPanel SlotLinea1;
    private javax.swing.JPanel SlotLinea2;
    private javax.swing.JPanel SlotLinea3;
    private javax.swing.JPanel SlotLinea4;
    private javax.swing.JPanel SlotLinea5;
    private javax.swing.JLabel jLabel10;
    // End of variables declaration//GEN-END:variables
}
