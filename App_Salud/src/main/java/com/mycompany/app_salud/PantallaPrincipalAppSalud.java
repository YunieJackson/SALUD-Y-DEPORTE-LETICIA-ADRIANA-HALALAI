/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.app_salud;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.io.File;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 *
 * @author Leticia
 */
public class PantallaPrincipalAppSalud extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaPrincipalAppSalud.class.getName());
    
    private ImagenCuadrada panel3Imagen;   
    private ImagenCuadrada panel4Imagen;   
    private JLabel ultimaEmocion;          
    private JLabel ultimaActividad;

    /**
     * Creates new form PantallaPrincipalAppSalud
     */
    public PantallaPrincipalAppSalud() {
             
        setTitle("APP SALUD");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,800);
        setLocationRelativeTo(null);
        
        getContentPane().setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        
        ImagenEscalada panelImagen = new ImagenEscalada(
        getClass().getResource("/images/snoopyfondoamarillo.png").getPath());
        panelImagen.setPreferredSize(new Dimension(200, 200));

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.0;  
        gbc.weighty = 0.25;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.ipadx = 200;
        add(panelImagen, gbc);

        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(new Color(253, 228, 146, 255));
        headerPanel.setPreferredSize(new Dimension(800, 200));
        
        JLabel titulo = new JLabel("REGISTRO DE EMOCIONES Y ACTIVIDAD FÍSICA");
        titulo.setFont(new Font("Arial", Font.BOLD, 36)); 
        titulo.setForeground(new Color(73, 71, 108));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setVerticalAlignment(SwingConstants.CENTER);  

        headerPanel.add(titulo);
        
        headerPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ajustarTamañoFuente(titulo, headerPanel);
            }
        });
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 3;  
        gbc.weightx = 1.0; 
        gbc.weighty = 0.25;
        gbc.ipadx = 0;
        gbc.fill = GridBagConstraints.BOTH;
        add(headerPanel, gbc);

        JPanel panel1 = new JPanel(new GridBagLayout());
        
        panel1.setBackground(new Color(235, 201, 41, 255));
        panel1.setPreferredSize(new Dimension(500, 200));
        
        JLabel tituloEmociones = new JLabel("TU ÚLTIMO REGISTRO DE EMOCIONES FUE:");
        tituloEmociones .setFont(new Font("Arial", Font.BOLD, 18)); 
        tituloEmociones .setForeground(new Color(73, 71, 108));
        tituloEmociones .setHorizontalAlignment(SwingConstants.CENTER);
        tituloEmociones .setVerticalAlignment(SwingConstants.CENTER);
        
        ultimaEmocion = new JLabel("HAZ UN REGISTRO");
        ultimaEmocion .setFont(new Font("Arial", Font.BOLD, 22)); 
        ultimaEmocion .setForeground(new Color(73, 71, 108));
        ultimaEmocion .setHorizontalAlignment(SwingConstants.CENTER);
        ultimaEmocion .setVerticalAlignment(SwingConstants.CENTER);
        
        GridBagConstraints gbcPanel1 = new GridBagConstraints();
        
        gbcPanel1.gridx = 0;
        gbcPanel1.fill = GridBagConstraints.HORIZONTAL;

        gbcPanel1.gridy = 0;
        panel1.add(tituloEmociones, gbcPanel1);
        
        gbcPanel1.gridy = 1;
        panel1.add(ultimaEmocion, gbcPanel1);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        gbc.weighty = 0.25;
        add(panel1, gbc);

        JPanel panel2 = new JPanel(new GridBagLayout());
        
        panel2.setBackground(new Color(73, 71, 108, 255));
        panel2.setPreferredSize(new Dimension(500, 200));
        
        JLabel tituloActividad = new JLabel("TU ÚLTIMO REGISTRO DE ACTIVIDAD FUE:");
        tituloActividad .setFont(new Font("Arial", Font.BOLD, 18)); 
        tituloActividad .setForeground(new Color(235, 201, 41));
        tituloActividad .setHorizontalAlignment(SwingConstants.CENTER);
        tituloActividad .setVerticalAlignment(SwingConstants.CENTER);
        
        ultimaActividad = new JLabel("HAZ UN REGISTRO");
        ultimaActividad .setFont(new Font("Arial", Font.BOLD, 22)); 
        ultimaActividad .setForeground(new Color(235, 201, 41));
        ultimaActividad .setHorizontalAlignment(SwingConstants.CENTER);
        ultimaActividad .setVerticalAlignment(SwingConstants.CENTER);

        GridBagConstraints gbcPanel2 = new GridBagConstraints();
        
        gbcPanel2.gridx = 0;
        gbcPanel2.fill = GridBagConstraints.HORIZONTAL;

        gbcPanel2.gridy = 0;
        panel2.add(tituloActividad, gbcPanel2);
        
        gbcPanel2.gridy = 1;
        panel2.add(ultimaActividad, gbcPanel2);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        add(panel2, gbc);

        JPanel panel3 = new JPanel(new GridBagLayout());
        
        panel3.setBackground(new Color(235, 201, 41, 255));
        panel3.setPreferredSize(new Dimension(500, 300));
        
        panel3Imagen = new ImagenCuadrada(
        getClass().getResource("/images/imgdefaultemocion.png").getPath());
        panel3Imagen.setPreferredSize(new Dimension(300, 300));
        panel3Imagen.setBackground(new Color(235, 201, 41, 255));
        GridBagConstraints gbcImagen = new GridBagConstraints();
        
        gbcImagen.gridx = 0;
        gbcImagen.gridy = 0;
        gbcImagen.weightx = 1.0;
        gbcImagen.weighty = 1.0;
        gbcImagen.fill = GridBagConstraints.BOTH;
        
        panel3.add(panel3Imagen, gbcImagen);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        gbc.weighty = 0.375;
        add(panel3, gbc);
        
        JPanel panel4 = new JPanel(new GridBagLayout());
        
        panel4.setBackground(new Color(73, 71, 108, 255));
        panel4.setPreferredSize(new Dimension(500, 300));
        
        panel4Imagen = new ImagenCuadrada(
        getClass().getResource("/images/imgdafaultactividad.png").getPath());
        panel3Imagen.setPreferredSize(new Dimension(500, 300));
        panel4Imagen.setBackground(new Color(73, 71, 108, 255));
        
        gbcImagen.gridx = 0;
        gbcImagen.gridy = 0;
        gbcImagen.weightx = 1.0;
        gbcImagen.weighty = 1.0;
        gbcImagen.fill = GridBagConstraints.BOTH;
        
        panel4.add(panel4Imagen, gbcImagen);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        add(panel4, gbc);

        JPanel panel5 = new JPanel(new GridBagLayout());
        
        panel5.setBackground(new Color(235, 201, 41, 255));
        panel5.setPreferredSize(new Dimension(500, 100));
        
        JButton registroEmociones = new JButton("REGISTRAR EMOCIÓN");
        
        registroEmociones.setFont(new Font("Arial", Font.BOLD, 18));
        registroEmociones.setBackground(new Color(73, 71, 108, 255)); 
        registroEmociones.setForeground(new Color(235, 201, 41, 255));
        registroEmociones.setFocusPainted(false);
        
        registroEmociones.addActionListener(e -> {
        PantallaEmociones ventanaEmociones = new PantallaEmociones();
        ventanaEmociones.setVisible(true);
        this.dispose();
        });
        
        panel5.add(registroEmociones);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0.125;
        add(panel5, gbc);

        JPanel panel6 = new JPanel(new GridBagLayout());
        
        panel6.setBackground(new Color(73, 71, 108, 255));
        panel6.setPreferredSize(new Dimension(500, 100));
        
        JButton registroActividad = new JButton("REGISTRAR ACTIVIDAD");
        
        registroActividad.setFont(new Font("Arial", Font.BOLD, 18));
        registroActividad.setBackground(new Color(235, 201, 41, 255)); 
        registroActividad.setForeground(new Color(73, 71, 108, 255));
        registroActividad.setFocusPainted(false);
        
        registroActividad.addActionListener(e -> {
        PantallaActividades ventanaActividades = new PantallaActividades();
        ventanaActividades.setVisible(true);
        this.dispose();
        });
        
        panel6.add(registroActividad);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        add(panel6, gbc);
        
        
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Salir");

        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> {
            int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que quieres salir?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        menu.add(itemSalir); 

        JMenu info = new JMenu("Información");

        JMenuItem informacion = new JMenuItem("Acerca de");
        informacion.addActionListener(e -> {
            String mensaje = "Primera versión, sin almacenado de datos.\n\n" +
                            "FUNCIONAMIENTO:\n" +
                            "• Registra emociones con fecha e intensidad del 1 al 10\n" +
                            "• Registra actividades físicas con duración en minutos\n" +
                            "• Visualiza el historial de los últimos registros\n" +
                            "• (los registros que se ven por el momento, son ficticios)\n" +
                            "• La pantalla principal muestra imágenes en función del último registro";

            JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Acerca de App Salud",
                JOptionPane.INFORMATION_MESSAGE
            );
        });
        
        JMenu menuReportes = new JMenu("Reportes");

        JMenuItem itemVerEmociones = new JMenuItem("Ver registros de emociones");
        itemVerEmociones.addActionListener(e -> {
            Excel.leerEmociones();
        });

        JMenuItem itemVerActividades = new JMenuItem("Ver registros de actividades");
        itemVerActividades.addActionListener(e -> {
            Excel.leerActividades();
        });

        menuReportes.add(itemVerEmociones);
        menuReportes.add(itemVerActividades);
        menuBar.add(menuReportes);
        info.add(informacion); 
        menuBar.add(menu); 
        menuBar.add(info);

        setJMenuBar(menuBar);
        
        
        actualizarPantallaPrincipal();
}
    
   private JPanel crearPanel(Color color, int w, int h) {
        JPanel p = new JPanel();
        p.setBackground(color);
        p.setPreferredSize(new Dimension(w, h));
        return p;
    }
   
   private static boolean verificarArchivoExistente(String nombreArchivo){
       return new File(nombreArchivo).exists();
   }
   
   //https://flyingjxswithjava.blogspot.com/2017/10/java-resize-font-size-automatically.html#:~:text=size%20of%20the%20text%20on%20the%20label%20to%20change
   
   private void ajustarTamañoFuente(JLabel label, JPanel panel) {
       
        Font labelFont = label.getFont();
        String labelText = label.getText();

        int stringWidth = label.getFontMetrics(labelFont).stringWidth(labelText);
        int componentWidth = panel.getWidth();
        int componentHeight = panel.getHeight();

        double widthRatio = (double) componentWidth / (double) stringWidth;
        int newFontSize = (int) (labelFont.getSize() * widthRatio);

        int fontSizeToUse = Math.min(newFontSize, componentHeight / 2); 
        fontSizeToUse = Math.max(fontSizeToUse, 12);

        label.setFont(new Font(labelFont.getName(), Font.BOLD, fontSizeToUse));
    }
   
   private void actualizarPantallaPrincipal() {
       
        if (DatosCompartidos.rutaImagenEmocion != null) {
            panel3Imagen.cambiarImagen(DatosCompartidos.rutaImagenEmocion);
            ultimaEmocion.setText(DatosCompartidos.ultimaEmocion.toUpperCase());
        }

        if (DatosCompartidos.rutaImagenActividad != null) {
            panel4Imagen.cambiarImagen(DatosCompartidos.rutaImagenActividad);
            ultimaActividad.setText(DatosCompartidos.ultimaActividad.toUpperCase());
        }
    
   }
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 650, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 445, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new PantallaPrincipalAppSalud().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
