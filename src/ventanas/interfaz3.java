/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ventanas;

import Tucamarero.Pago;
import javax.swing.JOptionPane;



public class interfaz3 extends javax.swing.JFrame {
    

    //Contenido del Menu
//Pizzas
double vPeperoniGrande = 8;
double vPeperoniMediana = 4;
double vPeperoniIndividual = 2.6;

double vJamonGrande = 7;
double vJamonMediana = 3.5;
double vJamonIndividual = 2.3;

double vMaizGrande = 7;
double vMaizMediana = 3.5;
double vMaizIndividual = 2.3;

//Bebidas
double vCocacola = 1;
double vPepsi = 0.90;
double vSevenUp = 1.2;

double vNestea = 1;
double vAgua = 0.80;

//Servicios Adicionales
double vTequeñosIndividual = 3;
double vTequeñosPareja = 5;
double vTequeñosFamiliar = 8;

double vPapitasIndividual = 2;
double vPapitasPareja = 4;
double vPapitasFamiliar = 7;
        

    public interfaz3() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Servicios = new javax.swing.JLabel();
        jButtonSalir = new javax.swing.JButton();
        reset = new javax.swing.JButton();
        Bebida = new javax.swing.JLabel();
        Tamano = new javax.swing.JLabel();
        Pizza = new javax.swing.JLabel();
        menu = new javax.swing.JLabel();
        PeperoniFamiliar = new javax.swing.JRadioButton();
        Familiares = new javax.swing.JLabel();
        JamonFamiliar = new javax.swing.JRadioButton();
        MaizFamiliar = new javax.swing.JRadioButton();
        Medianas = new javax.swing.JLabel();
        JamonMediana = new javax.swing.JRadioButton();
        MaizMediana = new javax.swing.JRadioButton();
        PeperoniMediana = new javax.swing.JRadioButton();
        Individuales = new javax.swing.JLabel();
        JamonIndividual = new javax.swing.JRadioButton();
        MaizIndividual = new javax.swing.JRadioButton();
        PeperoniIndividual = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        botonsiguiente = new javax.swing.JButton();
        Cocacola = new javax.swing.JRadioButton();
        Pepsi = new javax.swing.JRadioButton();
        SevenUp = new javax.swing.JRadioButton();
        Nestea = new javax.swing.JRadioButton();
        Otras = new javax.swing.JLabel();
        Agua = new javax.swing.JRadioButton();
        jLabel4 = new javax.swing.JLabel();
        TequeñosIndividual = new javax.swing.JRadioButton();
        TequeñosPareja = new javax.swing.JRadioButton();
        TequeñosFamiliar = new javax.swing.JRadioButton();
        jLabel5 = new javax.swing.JLabel();
        PapitasIndividual = new javax.swing.JRadioButton();
        PapitasPareja = new javax.swing.JRadioButton();
        PapitasFamiliar = new javax.swing.JRadioButton();
        Calcular = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Servicios.setBackground(new java.awt.Color(220, 0, 0));
        Servicios.setFont(new java.awt.Font("Poppins SemiBold", 0, 36)); // NOI18N
        Servicios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Servicios.setText("Servicios");
        Servicios.setToolTipText("");
        Servicios.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(Servicios, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 100, 210, -1));

        jButtonSalir.setBackground(new java.awt.Color(220, 0, 0));
        jButtonSalir.setFont(new java.awt.Font("Poppins SemiBold", 0, 11)); // NOI18N
        jButtonSalir.setForeground(new java.awt.Color(240, 240, 240));
        jButtonSalir.setText("Salir");
        jButtonSalir.setToolTipText("");
        jButtonSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSalirActionPerformed(evt);
            }
        });
        getContentPane().add(jButtonSalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 10, -1, -1));

        reset.setBackground(new java.awt.Color(255, 255, 255));
        reset.setFont(new java.awt.Font("Poppins", 1, 11)); // NOI18N
        reset.setForeground(new java.awt.Color(220, 0, 0));
        reset.setText("DESHACER PEDIDO");
        reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                resetActionPerformed(evt);
            }
        });
        getContentPane().add(reset, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 510, -1, -1));

        Bebida.setBackground(new java.awt.Color(220, 0, 0));
        Bebida.setFont(new java.awt.Font("Poppins SemiBold", 0, 36)); // NOI18N
        Bebida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Bebida.setText("Bebida");
        Bebida.setToolTipText("");
        Bebida.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(Bebida, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 100, 170, -1));

        Tamano.setBackground(new java.awt.Color(220, 0, 0));
        Tamano.setFont(new java.awt.Font("Poppins SemiBold", 0, 18)); // NOI18N
        Tamano.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Tamano.setToolTipText("");
        Tamano.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(Tamano, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 230, 130, -1));

        Pizza.setFont(new java.awt.Font("Poppins SemiBold", 0, 36)); // NOI18N
        Pizza.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Pizza.setText("Pizzas");
        Pizza.setToolTipText("");
        Pizza.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(Pizza, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 230, 50));

        menu.setBackground(new java.awt.Color(220, 0, 0));
        menu.setFont(new java.awt.Font("Poppins SemiBold", 0, 48)); // NOI18N
        menu.setForeground(new java.awt.Color(220, 0, 0));
        menu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        menu.setText("Menú");
        menu.setToolTipText("");
        menu.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        getContentPane().add(menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 880, -1));

        PeperoniFamiliar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PeperoniFamiliar.setText("Pizza de Peperoni..................8$");
        PeperoniFamiliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PeperoniFamiliarActionPerformed(evt);
            }
        });
        getContentPane().add(PeperoniFamiliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, -1, -1));

        Familiares.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        Familiares.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Familiares.setText("FAMILIARES");
        getContentPane().add(Familiares, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 170, 230, -1));

        JamonFamiliar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        JamonFamiliar.setText("Pizza de Jamón......................7$");
        JamonFamiliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JamonFamiliarActionPerformed(evt);
            }
        });
        getContentPane().add(JamonFamiliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 200, -1, -1));

        MaizFamiliar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        MaizFamiliar.setText("Pizza de Maiz........................7$");
        MaizFamiliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MaizFamiliarActionPerformed(evt);
            }
        });
        getContentPane().add(MaizFamiliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 220, 230, -1));

        Medianas.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        Medianas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Medianas.setText("MEDIANAS");
        getContentPane().add(Medianas, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 230, 20));

        JamonMediana.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        JamonMediana.setText("Pizza de Jamón..................3.5$");
        JamonMediana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JamonMedianaActionPerformed(evt);
            }
        });
        getContentPane().add(JamonMediana, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, -1, -1));

        MaizMediana.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        MaizMediana.setText("Pizza de Maiz.....................3.5$");
        MaizMediana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MaizMedianaActionPerformed(evt);
            }
        });
        getContentPane().add(MaizMediana, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, -1, -1));

        PeperoniMediana.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PeperoniMediana.setText("Pizza de Peperoni..................4$");
        PeperoniMediana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PeperoniMedianaActionPerformed(evt);
            }
        });
        getContentPane().add(PeperoniMediana, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, -1, -1));

        Individuales.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        Individuales.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Individuales.setText("INDIVIDUALES");
        getContentPane().add(Individuales, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 400, 220, -1));

        JamonIndividual.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        JamonIndividual.setText("Pizza de Jamón...................2.3$");
        JamonIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JamonIndividualActionPerformed(evt);
            }
        });
        getContentPane().add(JamonIndividual, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 440, -1, -1));

        MaizIndividual.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        MaizIndividual.setText("Pizza de Maiz.....................2.3$");
        MaizIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                MaizIndividualActionPerformed(evt);
            }
        });
        getContentPane().add(MaizIndividual, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 460, -1, -1));

        PeperoniIndividual.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PeperoniIndividual.setText("Pizza de Peperoni...............2.6$");
        PeperoniIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PeperoniIndividualActionPerformed(evt);
            }
        });
        getContentPane().add(PeperoniIndividual, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 480, -1, -1));

        jLabel3.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("GASEOSAS");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 170, 170, -1));

        botonsiguiente.setBackground(new java.awt.Color(255, 255, 255));
        botonsiguiente.setFont(new java.awt.Font("Poppins", 1, 11)); // NOI18N
        botonsiguiente.setForeground(new java.awt.Color(220, 0, 0));
        botonsiguiente.setText("PAGAR");
        botonsiguiente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonsiguienteActionPerformed(evt);
            }
        });
        getContentPane().add(botonsiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(603, 510, 90, -1));

        Cocacola.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Cocacola.setText("Cocacola..................1$");
        Cocacola.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CocacolaActionPerformed(evt);
            }
        });
        getContentPane().add(Cocacola, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 200, -1, -1));

        Pepsi.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Pepsi.setText("Pepsi..................0.90$");
        Pepsi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PepsiActionPerformed(evt);
            }
        });
        getContentPane().add(Pepsi, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 220, -1, -1));

        SevenUp.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        SevenUp.setText("SevenUp...............1.2$");
        SevenUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SevenUpActionPerformed(evt);
            }
        });
        getContentPane().add(SevenUp, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 240, -1, -1));

        Nestea.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Nestea.setText("Nestea.....................1$");
        Nestea.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NesteaActionPerformed(evt);
            }
        });
        getContentPane().add(Nestea, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 310, -1, -1));

        Otras.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        Otras.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Otras.setText("OTRAS");
        getContentPane().add(Otras, new org.netbeans.lib.awtextra.AbsoluteConstraints(352, 280, 170, -1));

        Agua.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        Agua.setText("Agua...................0.80$");
        Agua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AguaActionPerformed(evt);
            }
        });
        getContentPane().add(Agua, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 330, -1, -1));

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("TEQUEÑOS");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 170, 210, -1));

        TequeñosIndividual.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TequeñosIndividual.setText("Servicio Individual..............3$");
        TequeñosIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TequeñosIndividualActionPerformed(evt);
            }
        });
        getContentPane().add(TequeñosIndividual, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 200, -1, -1));

        TequeñosPareja.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TequeñosPareja.setText("Servicio en Pareja...............5$");
        TequeñosPareja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TequeñosParejaActionPerformed(evt);
            }
        });
        getContentPane().add(TequeñosPareja, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 220, -1, -1));

        TequeñosFamiliar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        TequeñosFamiliar.setText("Servicio Familiar.................8$");
        TequeñosFamiliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TequeñosFamiliarActionPerformed(evt);
            }
        });
        getContentPane().add(TequeñosFamiliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 240, -1, -1));

        jLabel5.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("PAPAS FRITAS");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(611, 280, 210, -1));

        PapitasIndividual.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PapitasIndividual.setText("Servicio Individual...............2$");
        PapitasIndividual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PapitasIndividualActionPerformed(evt);
            }
        });
        getContentPane().add(PapitasIndividual, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 310, -1, -1));

        PapitasPareja.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PapitasPareja.setText("Servicio en Pareja................4$");
        PapitasPareja.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PapitasParejaActionPerformed(evt);
            }
        });
        getContentPane().add(PapitasPareja, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 330, -1, -1));

        PapitasFamiliar.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        PapitasFamiliar.setText("Servicio Familiar..................7$");
        PapitasFamiliar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PapitasFamiliarActionPerformed(evt);
            }
        });
        getContentPane().add(PapitasFamiliar, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 350, -1, -1));

        Calcular.setBackground(new java.awt.Color(255, 255, 255));
        Calcular.setFont(new java.awt.Font("Poppins", 1, 11)); // NOI18N
        Calcular.setForeground(new java.awt.Color(220, 0, 0));
        Calcular.setText("VER MONTO TOTAL");
        Calcular.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CalcularActionPerformed(evt);
            }
        });
        getContentPane().add(Calcular, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 510, 160, -1));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Fondo.png"))); // NOI18N
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 880, 580));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSalirActionPerformed
        // TODO add your handling code here:
        System.exit(0);
    }//GEN-LAST:event_jButtonSalirActionPerformed

    private void PeperoniFamiliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PeperoniFamiliarActionPerformed
     if(PeperoniFamiliar.isSelected()){
         MaizMediana.setSelected(false);
         
     }
    }//GEN-LAST:event_PeperoniFamiliarActionPerformed

    private void JamonFamiliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JamonFamiliarActionPerformed
        if(JamonFamiliar.isSelected()){
        PeperoniFamiliar.setSelected(false);    
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        
        JamonMediana.setSelected(false);
        JamonIndividual.setSelected(false);
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_JamonFamiliarActionPerformed

    private void MaizFamiliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MaizFamiliarActionPerformed
         if(MaizFamiliar.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false);
        JamonMediana.setSelected(false);
        JamonIndividual.setSelected(false);
        
        
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_MaizFamiliarActionPerformed

    private void JamonMedianaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JamonMedianaActionPerformed
        if(JamonMediana.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false);  
        JamonIndividual.setSelected(false);
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_JamonMedianaActionPerformed

    private void MaizMedianaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MaizMedianaActionPerformed
          if(MaizMediana.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false); 
        JamonMediana.setSelected(false); 
        JamonIndividual.setSelected(false);
        
        MaizFamiliar.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_MaizMedianaActionPerformed

    private void PeperoniMedianaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PeperoniMedianaActionPerformed
         if(PeperoniMediana.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false); 
        JamonMediana.setSelected(false); 
        JamonIndividual.setSelected(false);
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_PeperoniMedianaActionPerformed

    private void JamonIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JamonIndividualActionPerformed
        if(JamonIndividual.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false); 
        JamonMediana.setSelected(false); 
       
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_JamonIndividualActionPerformed

    private void MaizIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_MaizIndividualActionPerformed
       if(MaizIndividual.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false); 
        JamonMediana.setSelected(false); 
        JamonIndividual.setSelected(false); 
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        
        }
    }//GEN-LAST:event_MaizIndividualActionPerformed

    private void PeperoniIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PeperoniIndividualActionPerformed
       if(PeperoniIndividual.isSelected()){
             
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        
        
        JamonFamiliar.setSelected(false); 
        JamonMediana.setSelected(false); 
        JamonIndividual.setSelected(false); 
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        }
    }//GEN-LAST:event_PeperoniIndividualActionPerformed

    private void botonsiguienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_botonsiguienteActionPerformed
        if(!PeperoniFamiliar.isSelected() && 
    !PeperoniFamiliar.isSelected() && 
    !PeperoniIndividual.isSelected() &&
    !PeperoniMediana.isSelected() &&
    !PeperoniIndividual.isSelected() &&
    !JamonFamiliar.isSelected() &&
    !JamonMediana.isSelected() &&
    !JamonIndividual.isSelected()&&
    !MaizFamiliar.isSelected()&&
    !MaizMediana.isSelected()&&
    !MaizIndividual.isSelected()&&
    !Cocacola.isSelected()&&
    !Pepsi.isSelected()&&
    !SevenUp.isSelected()&&
    !Agua.isSelected()&&
    !Nestea.isSelected()&&
    !TequeñosIndividual.isSelected()&&
    !TequeñosPareja.isSelected()&&
    !TequeñosFamiliar.isSelected()&&
    !PapitasIndividual.isSelected()&&
    !PapitasPareja.isSelected()&&
    !PapitasFamiliar.isSelected()) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar al menos un item","Mensaje de Error",JOptionPane.ERROR_MESSAGE);
        }
        else{
         Pago p1 = new Pago();
         p1.Pago();
       
            interfaz inter = new interfaz();
       inter.setVisible(true);
        }
        
    }//GEN-LAST:event_botonsiguienteActionPerformed

    private void resetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_resetActionPerformed
       
        PeperoniFamiliar.setSelected(false);
        PeperoniMediana.setSelected(false);
        PeperoniIndividual.setSelected(false);
        
        JamonFamiliar.setSelected(false);
        JamonMediana.setSelected(false);
        JamonIndividual.setSelected(false);
        
        MaizFamiliar.setSelected(false);
        MaizMediana.setSelected(false);
        MaizIndividual.setSelected(false);
        
        Cocacola.setSelected(false);
        Pepsi.setSelected(false);
        SevenUp.setSelected(false);
        
        Nestea.setSelected(false);
        Agua.setSelected(false);
        
        TequeñosIndividual.setSelected(false);
        TequeñosPareja.setSelected(false);
        TequeñosFamiliar.setSelected(false);
        
        PapitasIndividual.setSelected(false);
        PapitasPareja.setSelected(false);
        PapitasFamiliar.setSelected(false);
        
        
        float subtotal = 0;
        
    }//GEN-LAST:event_resetActionPerformed

    private void CocacolaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CocacolaActionPerformed
        // TODO add your handling code here:
        if(Cocacola.isSelected()){
            Pepsi.setSelected(false);
        SevenUp.setSelected(false);
         Nestea.setSelected(false);
         Agua.setSelected(false);
        }   
    }//GEN-LAST:event_CocacolaActionPerformed

    private void PepsiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PepsiActionPerformed
        // TODO add your handling code here:
        if(Pepsi.isSelected()){
            Cocacola.setSelected(false);
        SevenUp.setSelected(false);
         Nestea.setSelected(false);
        Agua.setSelected(false);
        }
    }//GEN-LAST:event_PepsiActionPerformed

    private void SevenUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SevenUpActionPerformed
        // TODO add your handling code here:
        if(SevenUp.isSelected()){
            Cocacola.setSelected(false);
        Pepsi.setSelected(false);
         Nestea.setSelected(false);
        Agua.setSelected(false);
        }
    }//GEN-LAST:event_SevenUpActionPerformed

    private void CalcularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CalcularActionPerformed
        // TODO add your handling code here:
        
        double subtotal = 0;
        
        
        //Pizzas
        
        if(PeperoniFamiliar.isSelected()){            
            subtotal += vPeperoniGrande;
        }else if(PeperoniMediana.isSelected()){
            subtotal += vPeperoniMediana;
        }else if(PeperoniIndividual.isSelected()){
            subtotal += vPeperoniIndividual;
        }else if(JamonFamiliar.isSelected()){
            subtotal += vJamonGrande;
        } else if(JamonMediana.isSelected()){
            subtotal += vJamonMediana;
        }else if(JamonIndividual.isSelected()){
            subtotal += vJamonIndividual;
        }else if(MaizFamiliar.isSelected()){
            subtotal += vMaizGrande;
        } else if(MaizMediana.isSelected()){
            subtotal += vMaizMediana;
        }else if(MaizIndividual.isSelected()){
            subtotal += vMaizIndividual;
        }
        
        //Bebidas
        if(Cocacola.isSelected()){
            subtotal += vCocacola;   
        } else if(Pepsi.isSelected()){
            subtotal += vPepsi;
        }else if(SevenUp.isSelected()){
            subtotal += vSevenUp;
        }else if(Agua.isSelected()){
            subtotal += vAgua;
        }else if(Nestea.isSelected()){
            subtotal += vNestea;
        }
        
        //Servicios Adicionales
        if(TequeñosIndividual.isSelected()){
            subtotal += vTequeñosIndividual;
        } else if(TequeñosPareja.isSelected()){
            subtotal += vTequeñosPareja;
        }else if(TequeñosFamiliar.isSelected()){
            subtotal += vTequeñosFamiliar;
        }else if(PapitasIndividual.isSelected()){
            subtotal += vPapitasIndividual;
        }else if(PapitasPareja.isSelected()){
            subtotal += vPapitasPareja;
        }else if(PapitasFamiliar.isSelected()){
            subtotal += vPapitasFamiliar;
        }
        
        JOptionPane.showMessageDialog(null, "El monto total es de: " + subtotal + "$"
                + " "
                + "Presione el botón PAGAR para efectuar su pago");
    }//GEN-LAST:event_CalcularActionPerformed

    private void NesteaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NesteaActionPerformed
        // TODO add your handling code here:
        if (Nestea.isSelected()){
            Cocacola.setSelected(false);
        Pepsi.setSelected(false);
         SevenUp.setSelected(false);
        Agua.setSelected(false);
        }
        
    }//GEN-LAST:event_NesteaActionPerformed

    private void AguaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AguaActionPerformed
        // TODO add your handling code here:
        if (Agua.isSelected()){
            Cocacola.setSelected(false);
        Pepsi.setSelected(false);
         SevenUp.setSelected(false);
        Nestea.setSelected(false);
        }
    }//GEN-LAST:event_AguaActionPerformed

    private void TequeñosIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TequeñosIndividualActionPerformed
        // TODO add your handling code here:
        if(TequeñosIndividual.isSelected()){
        
        TequeñosPareja.setSelected(false);
        TequeñosFamiliar.setSelected(false);
        
        PapitasIndividual.setSelected(false);
        PapitasPareja.setSelected(false);
        PapitasFamiliar.setSelected(false);
            
        }
    }//GEN-LAST:event_TequeñosIndividualActionPerformed

    private void TequeñosParejaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TequeñosParejaActionPerformed
        // TODO add your handling code here:
        if(TequeñosPareja.isSelected()){
        TequeñosIndividual.setSelected(false);
        TequeñosFamiliar.setSelected(false);
        
        PapitasIndividual.setSelected(false);
        PapitasPareja.setSelected(false);
        PapitasFamiliar.setSelected(false);
        }
    }//GEN-LAST:event_TequeñosParejaActionPerformed

    private void TequeñosFamiliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TequeñosFamiliarActionPerformed
        // TODO add your handling code here:
        if(TequeñosFamiliar.isSelected()){
            
        TequeñosPareja.setSelected(false);
        TequeñosIndividual.setSelected(false);
       
        PapitasIndividual.setSelected(false);
        PapitasPareja.setSelected(false);
        PapitasFamiliar.setSelected(false);
        
        }
    }//GEN-LAST:event_TequeñosFamiliarActionPerformed

    private void PapitasIndividualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PapitasIndividualActionPerformed
        // TODO add your handling code here:
        if(PapitasIndividual.isSelected()){
        TequeñosFamiliar.setSelected(false);    
        TequeñosPareja.setSelected(false);
        TequeñosIndividual.setSelected(false);
       
        
        PapitasPareja.setSelected(false);
        PapitasFamiliar.setSelected(false);
        
        }
    }//GEN-LAST:event_PapitasIndividualActionPerformed

    private void PapitasParejaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PapitasParejaActionPerformed
        // TODO add your handling code here:
         if(PapitasPareja.isSelected()){
        TequeñosFamiliar.setSelected(false);    
        TequeñosPareja.setSelected(false);
        TequeñosIndividual.setSelected(false);
       
        PapitasIndividual.setSelected(false);
        PapitasFamiliar.setSelected(false);
    }//GEN-LAST:event_PapitasParejaActionPerformed
    }
    
    private void PapitasFamiliarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PapitasFamiliarActionPerformed
        // TODO add your handling code here:
        if(PapitasFamiliar.isSelected()){
        TequeñosFamiliar.setSelected(false);    
        TequeñosPareja.setSelected(false);
        TequeñosIndividual.setSelected(false);
       
        PapitasIndividual.setSelected(false);
        PapitasPareja.setSelected(false);
        
        
    }                                      
    }//GEN-LAST:event_PapitasFamiliarActionPerformed

 
    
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(interfaz3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(interfaz3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(interfaz3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(interfaz3.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new interfaz3().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton Agua;
    private javax.swing.JLabel Bebida;
    private javax.swing.JButton Calcular;
    private javax.swing.JRadioButton Cocacola;
    private javax.swing.JLabel Familiares;
    private javax.swing.JLabel Individuales;
    private javax.swing.JRadioButton JamonFamiliar;
    private javax.swing.JRadioButton JamonIndividual;
    private javax.swing.JRadioButton JamonMediana;
    private javax.swing.JRadioButton MaizFamiliar;
    private javax.swing.JRadioButton MaizIndividual;
    private javax.swing.JRadioButton MaizMediana;
    private javax.swing.JLabel Medianas;
    private javax.swing.JRadioButton Nestea;
    private javax.swing.JLabel Otras;
    private javax.swing.JRadioButton PapitasFamiliar;
    private javax.swing.JRadioButton PapitasIndividual;
    private javax.swing.JRadioButton PapitasPareja;
    private javax.swing.JRadioButton PeperoniFamiliar;
    private javax.swing.JRadioButton PeperoniIndividual;
    private javax.swing.JRadioButton PeperoniMediana;
    private javax.swing.JRadioButton Pepsi;
    private javax.swing.JLabel Pizza;
    private javax.swing.JLabel Servicios;
    private javax.swing.JRadioButton SevenUp;
    private javax.swing.JLabel Tamano;
    private javax.swing.JRadioButton TequeñosFamiliar;
    private javax.swing.JRadioButton TequeñosIndividual;
    private javax.swing.JRadioButton TequeñosPareja;
    private javax.swing.JButton botonsiguiente;
    private javax.swing.JButton jButtonSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel menu;
    private javax.swing.JButton reset;
    // End of variables declaration//GEN-END:variables
}
