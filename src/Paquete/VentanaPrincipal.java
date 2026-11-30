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
import javax.swing.ImageIcon;
import javax.swing.JButton;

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
    
    //El resto
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName());

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal(int _numeroLineas, Nivel _nivel) {
        numeroLineas = _numeroLineas;
        nivel = _nivel;
        initComponents();
        this.setExtendedState(MAXIMIZED_BOTH);
        this.validate();
        this.setResizable(false);
        crearSlotsDefensas();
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
    private void crearSlotsDefensas() {
        JPanel[] slotsLineas = {SlotLinea1,SlotLinea2,SlotLinea3,SlotLinea4,SlotLinea5};
        int contador = 1;
        for (JPanel p:slotsLineas) {
            JButton d1 = new JButton();
            d1.setBounds(0,0,123,123);
            d1.setContentAreaFilled(false);
            d1.setBorderPainted(false);
            d1.setOpaque(false);
            
            JButton d2 = new JButton();
            d2.setBounds(124,0,123,123);
            d2.setContentAreaFilled(false);
            d2.setBorderPainted(false);
            d2.setOpaque(false);
            
            JButton d3 = new JButton();
            d3.setBounds(248,0,123,123);
            d3.setContentAreaFilled(false);
            d3.setBorderPainted(false);
            d3.setOpaque(false);
            
            p.add(d1);
            p.add(d2);
            p.add(d3);
        }
        
    }
    public void crearEnemigo(int slot, int id) {
        JLabel e = new JLabel();
        e.setBounds(SlotLinea1.getWidth(), 0, SlotLinea1.getHeight()/2, SlotLinea1.getHeight());
        e.setName(""+id);
        enemigos.add(e);
        switch(slot) {
            case 1:
                SlotLinea1.add(e);
                break;
            case 2:
                SlotLinea2.add(e);
                break;
            case 3:
                SlotLinea3.add(e);
                break;
            case 4:
                SlotLinea4.add(e);
                break;
            case 5:
                SlotLinea5.add(e);
                break;
        }
        PanelCentro.repaint();
    }
    public void moverEnemigo(int id, double x) {
       for (JLabel e:enemigos) {
           if (e.getName().equals(""+id)) {
               e.setLocation((int)Math.round(x), e.getY());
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
                        break;
                    case 3: //ciencias
                        break;
                    case 4: //humanas
                        break;
                    case 5: //artes
                        break;
            }
                break;
            case 1: //Para Especialidad
                
                break;
            default:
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
        SlotLinea2 = new javax.swing.JPanel();
        SlotLinea3 = new javax.swing.JPanel();
        SlotLinea4 = new javax.swing.JPanel();
        SlotLinea5 = new javax.swing.JPanel();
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
            .addGap(0, 0, Short.MAX_VALUE)
        );
        PuertaLayout.setVerticalGroup(
            PuertaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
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
        BotonInterior1.setContentAreaFilled(false);
        BotonInterior1.setDoubleBuffered(true);
        BotonInterior1.setFocusCycleRoot(true);
        BotonInterior1.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior1.addActionListener(this::BotonInterior1ActionPerformed);
        LineaInterior1.add(BotonInterior1);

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

        BotonInterior3.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior3.addActionListener(this::BotonInterior3ActionPerformed);
        LineaInterior2.add(BotonInterior3);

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

        BotonInterior5.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior5.addActionListener(this::BotonInterior5ActionPerformed);
        LineaInterior3.add(BotonInterior5);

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

        BotonInterior7.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior7.addActionListener(this::BotonInterior7ActionPerformed);
        LineaInterior4.add(BotonInterior7);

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

        BotonInterior9.setPreferredSize(new java.awt.Dimension(0, 0));
        BotonInterior9.addActionListener(this::BotonInterior9ActionPerformed);
        LineaInterior5.add(BotonInterior9);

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
        System.exit(0);
    }//GEN-LAST:event_BotonCerrarActionPerformed

    private void BotonInterior1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior1ActionPerformed
        decidirQueHaceBotonEdificio(0);
    }//GEN-LAST:event_BotonInterior1ActionPerformed

    private void BotonInterior3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior3ActionPerformed

    private void BotonInterior4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior4ActionPerformed

    private void BotonInterior5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior5ActionPerformed

    private void BotonInterior6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior6ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior6ActionPerformed

    private void BotonInterior7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior7ActionPerformed

    private void BotonInterior8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior8ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior8ActionPerformed

    private void BotonInterior9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior9ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior9ActionPerformed

    private void BotonInterior10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior10ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior10ActionPerformed

    private void BotonInterior2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BotonInterior2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BotonInterior2ActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VentanaPrincipal(numeroLineas,nivel).setVisible(true));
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
    private javax.swing.JPanel SlotLinea1;
    private javax.swing.JPanel SlotLinea2;
    private javax.swing.JPanel SlotLinea3;
    private javax.swing.JPanel SlotLinea4;
    private javax.swing.JPanel SlotLinea5;
    private javax.swing.JLabel jLabel10;
    // End of variables declaration//GEN-END:variables
}
