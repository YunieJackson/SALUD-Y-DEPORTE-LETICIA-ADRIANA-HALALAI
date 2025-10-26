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
import java.net.MalformedURLException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.SwingConstants;

/**
 *
 * @author Leticia
 */
public class PantallaEmociones extends javax.swing.JFrame {
    
    private ImagenCuadrada panel3Imagen;
    private java.util.Map<String, String> mapaImagenesEmociones;
    private DefaultListModel<String> modeloLista; 
    private JComboBox<String> comboEmociones; 
    private JSlider sliderIntensidad;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PantallaEmociones.class.getName());

    /**
     * Creates new form PantallaPrincipalAppSalud
     */
    public PantallaEmociones() {
        
        //51, 55, 64 color oscuro
        //162, 165, 170 color claro
             
        setTitle("EMOCIONES");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000,800);
        setLocationRelativeTo(null);
        
        getContentPane().setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        
        mapaImagenesEmociones = new java.util.HashMap<>();
        mapaImagenesEmociones.put("Feliz", getClass().getResource("/images/feliz.png").getPath());
        mapaImagenesEmociones.put("Triste", getClass().getResource("/images/triste.png").getPath());
        mapaImagenesEmociones.put("Enfadado", getClass().getResource("/images/enfado.png").getPath());
        mapaImagenesEmociones.put("Enamorado", getClass().getResource("/images/enamorado.png").getPath());
        mapaImagenesEmociones.put("Cansado", getClass().getResource("/images/cansado.png").getPath());
        mapaImagenesEmociones.put("Tranquilo", getClass().getResource("/images/relajado.png").getPath());
        mapaImagenesEmociones.put("Preocupado", getClass().getResource("/images/preocupado.png").getPath());  
        
        
        try {
            URL urlImagen = new URL("https://i.pinimg.com/736x/e0/db/1c/e0db1c1b15c1118cd1c6a84e5c2fd410.jpg");
            ImagenEscalada panelImagen = new ImagenEscalada(urlImagen);
            panelImagen.setPreferredSize(new Dimension(200, 200));

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 0.0;  
            gbc.weighty = 0.25;
            gbc.fill = GridBagConstraints.BOTH;
            gbc.ipadx = 200;
            add(panelImagen, gbc);

        } catch (MalformedURLException e) {
            System.out.println(e.getMessage());
        }

        JPanel headerPanel = new JPanel(new GridBagLayout());
        headerPanel.setBackground(new Color(206, 219, 254, 255));
        headerPanel.setPreferredSize(new Dimension(800, 200));
        
        JLabel titulo = new JLabel("REGISTRO DE EMOCIONES");
        titulo.setFont(new Font("Arial", Font.BOLD, 36)); 
        titulo.setForeground(new Color(51, 55, 64));
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        titulo.setVerticalAlignment(SwingConstants.CENTER);  

        headerPanel.add(titulo);
        
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 3;  
        gbc.weightx = 1.0; 
        gbc.weighty = 0.25;
        gbc.ipadx = 0;
        gbc.fill = GridBagConstraints.BOTH;
        add(headerPanel, gbc);

        JPanel panel1 = new JPanel(new GridBagLayout());
        panel1.setBackground(new Color(162, 165, 170, 255));
        panel1.setPreferredSize(new Dimension(500, 100));

        JLabel tituloEmociones = new JLabel("REGISTRA LA EMOCIÓN DE HOY");
        tituloEmociones.setFont(new Font("Arial", Font.BOLD, 24));
        tituloEmociones.setForeground(new Color(51, 55, 64));
        tituloEmociones.setHorizontalAlignment(SwingConstants.CENTER);


        GridBagConstraints gbcPanel1 = new GridBagConstraints();
        gbcPanel1.gridx = 0;
        gbcPanel1.fill = GridBagConstraints.HORIZONTAL;

        gbcPanel1.gridy = 0;
        panel1.add(tituloEmociones, gbcPanel1);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        gbc.weighty = 0.125;
        add(panel1, gbc);

        JPanel panel2 = new JPanel(new GridBagLayout());
        panel2.setBackground(new Color(51, 55, 64, 255));
        panel2.setPreferredSize(new Dimension(500, 200));

        LocalDate fechaActual = LocalDate.now();
        DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd 'de' MMMM 'de' yyyy", new Locale("es", "ES"));
        String fechaFormateada = fechaActual.format(formatoFecha);

        JLabel labelFecha = new JLabel("HOY ES:");
        labelFecha.setFont(new Font("Arial", Font.BOLD, 18));
        labelFecha.setForeground(new Color(235, 201, 41));
        labelFecha.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel labelFechaActual = new JLabel(fechaFormateada.toUpperCase());
        labelFechaActual.setFont(new Font("Arial", Font.BOLD, 20));
        labelFechaActual.setForeground(new Color(162, 165, 170));
        labelFechaActual.setHorizontalAlignment(SwingConstants.CENTER);

        GridBagConstraints gbcPanel2 = new GridBagConstraints();
        gbcPanel2.gridx = 0;
        gbcPanel2.fill = GridBagConstraints.HORIZONTAL;

        gbcPanel2.gridy = 0;
        gbcPanel2.insets = new java.awt.Insets(10, 10, 5, 10);
        panel2.add(labelFecha, gbcPanel2);

        gbcPanel2.gridy = 1;
        gbcPanel2.insets = new java.awt.Insets(5, 10, 10, 10);
        panel2.add(labelFechaActual, gbcPanel2);

        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        add(panel2, gbc);

        JPanel panel3A = new JPanel(new GridBagLayout());
        panel3A.setBackground(new Color(162, 165, 170, 255));

        JLabel labelCombo = new JLabel("SELECCIONA UNA EMOCIÓN: ");
        labelCombo.setFont(new Font("Arial", Font.BOLD, 15));
        labelCombo.setForeground(new Color(51, 55, 64));

        String[] emociones = {"Selecciona", "Feliz", "Triste", "Enfadado", "Enamorado", "Cansado", "Tranquilo", "Preocupado"};
        comboEmociones = new JComboBox<>(emociones);

        comboEmociones.setFont(new Font("Arial", Font.PLAIN, 14));
        comboEmociones.setBackground(new Color(73, 71, 108, 255)); 
        comboEmociones.setForeground(new Color(235, 201, 41, 255)); 
        comboEmociones.setPreferredSize(new Dimension(180, 30));
        
        comboEmociones.addActionListener(e -> {
            String emocionSeleccionada = (String) comboEmociones.getSelectedItem();
            String rutaImagen = mapaImagenesEmociones.get(emocionSeleccionada);
            if (rutaImagen != null) {
                panel3Imagen.cambiarImagen(rutaImagen);
            }
        });

        GridBagConstraints gbcSubpanel = new GridBagConstraints();
        gbcSubpanel.gridx = 0;
        gbcSubpanel.gridy = 0;
        gbcSubpanel.insets = new java.awt.Insets(10, 10, 5, 10);
        panel3A.add(labelCombo, gbcSubpanel);

        gbcSubpanel.gridy = 1;
        gbcSubpanel.insets = new java.awt.Insets(5, 10, 10, 10); 
        panel3A.add(comboEmociones, gbcSubpanel); 

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 1;
        gbc.gridheight = 1;
        gbc.weightx = 0.25;
        gbc.weighty = 0.25;
        add(panel3A, gbc);

        JPanel panel3B = new JPanel(new GridBagLayout());
        panel3B.setBackground(new Color(162, 165, 170, 255));

        panel3Imagen = new ImagenCuadrada(
            getClass().getResource("/images/imgdefaultemocion.png").getPath());
        panel3Imagen.setBackground(new Color(162, 165, 170, 255));

        GridBagConstraints gbcImagen3B = new GridBagConstraints();
        gbcImagen3B.gridx = 0;
        gbcImagen3B.gridy = 0;
        gbcImagen3B.weightx = 1.0;
        gbcImagen3B.weighty = 1.0;
        gbcImagen3B.fill = GridBagConstraints.BOTH;
        panel3B.add(panel3Imagen, gbcImagen3B);

        gbc.gridx = 1;
        gbc.weightx = 0.25;
        add(panel3B, gbc);

        JPanel panel3C = new JPanel(new GridBagLayout());
        panel3C.setBackground(new Color(162, 165, 170, 255));

        JLabel labelIntensidad = new JLabel("INTENSIDAD:");
        labelIntensidad.setFont(new Font("Arial", Font.BOLD, 18));
        labelIntensidad.setForeground(new Color(51, 55, 64));

        sliderIntensidad = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);

        sliderIntensidad.setMajorTickSpacing(1);  
        sliderIntensidad.setMinorTickSpacing(1);   
        sliderIntensidad.setPaintTicks(true);      
        sliderIntensidad.setPaintLabels(true);     
        sliderIntensidad.setSnapToTicks(true);     

        sliderIntensidad.setBackground(new Color(162, 165, 170, 255)); 
        sliderIntensidad.setForeground(new Color(51, 55, 64));         

        sliderIntensidad.setPreferredSize(new Dimension(300, 50));

        JLabel labelValor = new JLabel("[5]");
        labelValor.setFont(new Font("Arial", Font.BOLD, 16));
        labelValor.setForeground(new Color(51, 55, 64));

        sliderIntensidad.addChangeListener(e -> {
            int valor = sliderIntensidad.getValue();
            labelValor.setText("[" + valor + "]");
        });

        GridBagConstraints gbcSubpanel3C = new GridBagConstraints();
        gbcSubpanel3C.gridx = 0;
        gbcSubpanel3C.gridy = 0;
        gbcSubpanel3C.insets = new java.awt.Insets(10, 10, 5, 10);
        panel3C.add(labelIntensidad, gbcSubpanel3C);

        gbcSubpanel3C.gridy = 1;
        gbcSubpanel3C.insets = new java.awt.Insets(5, 10, 5, 10);
        panel3C.add(sliderIntensidad, gbcSubpanel3C);

        gbcSubpanel3C.gridy = 2;
        gbcSubpanel3C.insets = new java.awt.Insets(5, 10, 10, 10);
        panel3C.add(labelValor, gbcSubpanel3C);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 0.5;
        gbc.weighty = 0.125;
        add(panel3C, gbc);
        
        JPanel panel4 = new JPanel(new GridBagLayout());
        panel4.setBackground(new Color(51, 55, 64, 255));
        panel4.setPreferredSize(new Dimension(500, 300));

        JLabel tituloHistorial = new JLabel("ÚLTIMOS REGISTROS");
        tituloHistorial.setFont(new Font("Arial", Font.BOLD, 18));
        tituloHistorial.setForeground(new Color(235, 201, 41));
        tituloHistorial.setHorizontalAlignment(SwingConstants.CENTER);

        modeloLista = new DefaultListModel<>();
        
        cargarRegistrosDesdeExcel();

        JList<String> listaHistorial = new JList<>(modeloLista);
        listaHistorial.setFont(new Font("Arial", Font.PLAIN, 14));
        listaHistorial.setBackground(new Color(162, 165, 170, 255));
        listaHistorial.setForeground(new Color(51, 55, 64));
        listaHistorial.setSelectionBackground(new Color(235, 201, 41));
        listaHistorial.setSelectionForeground(new Color(51, 55, 64));

        JScrollPane scrollPane = new JScrollPane(listaHistorial);
        scrollPane.setPreferredSize(new Dimension(450, 250));

        GridBagConstraints gbcPanel4 = new GridBagConstraints();
        gbcPanel4.gridx = 0;
        gbcPanel4.gridy = 0;
        gbcPanel4.insets = new java.awt.Insets(10, 10, 5, 10);
        panel4.add(tituloHistorial, gbcPanel4);

        gbcPanel4.gridy = 1;
        gbcPanel4.weightx = 1.0;
        gbcPanel4.weighty = 1.0;
        gbcPanel4.fill = GridBagConstraints.BOTH;
        gbcPanel4.insets = new java.awt.Insets(5, 10, 10, 10);
        panel4.add(scrollPane, gbcPanel4);

        gbc.gridy = 2;
        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 2;
        gbc.weightx = 0.5;
        gbc.weighty = 0.375;
        add(panel4, gbc);

        JPanel panel5 = new JPanel(new GridBagLayout());
        
        panel5.setBackground(new Color(162, 165, 170, 255));
        panel5.setPreferredSize(new Dimension(500, 100));
        
        JButton registroEmociones = new JButton("REGISTRAR EMOCIÓN");
        
        registroEmociones.setFont(new Font("Arial", Font.BOLD, 18));
        registroEmociones.setBackground(new Color(51, 55, 64, 255)); 
        registroEmociones.setForeground(new Color(162, 165, 170, 255));
        registroEmociones.setFocusPainted(false);
        
        registroEmociones.addActionListener(e -> {
        String emocionSeleccionada = (String) comboEmociones.getSelectedItem();
        int intensidad = sliderIntensidad.getValue();

            if (!"Selecciona".equals(emocionSeleccionada)) {
                LocalDate fecha = LocalDate.now();
                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                String fechaString = fecha.format(formato);

                String registro = fechaString + " - " + emocionSeleccionada + " (" + intensidad + "/10)";

                modeloLista.add(0, registro);
                
                DatosCompartidos.ultimaEmocion = emocionSeleccionada;
                DatosCompartidos.ultimaIntensidad = intensidad;
                DatosCompartidos.rutaImagenEmocion = mapaImagenesEmociones.get(emocionSeleccionada);
                
                Excel.guardarEmocion(emocionSeleccionada, intensidad, DatosCompartidos.rutaImagenEmocion);

            }
        });
        
        panel5.add(registroEmociones);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.weighty = 0.125;
        add(panel5, gbc);

        JPanel panel6 = new JPanel(new GridBagLayout());
        panel6.setBackground(new Color(51, 55, 64, 255));
        panel6.setPreferredSize(new Dimension(500, 100));

        JButton botonVolver = new JButton("VOLVER");
        botonVolver.setFont(new Font("Arial", Font.BOLD, 18));
        botonVolver.setBackground(new Color(162, 165, 170, 255));
        botonVolver.setForeground(new Color(51, 55, 64, 255));
        botonVolver.setFocusPainted(false);

        botonVolver.addActionListener(e -> {
        PantallaPrincipalAppSalud ventanaPrincipal = new PantallaPrincipalAppSalud();
        ventanaPrincipal.setVisible(true);
        this.dispose();
        });

        panel6.add(botonVolver);

        gbc.gridy = 4;
        gbc.gridx = 2;
        gbc.gridwidth = 2;
        gbc.gridheight = 1;
        gbc.weighty = 0.125;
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

        info.add(informacion); 
        menuBar.add(menu); 
        menuBar.add(info);

        setJMenuBar(menuBar);
        
    }
    
   private JPanel crearPanel(Color color, int w, int h) {
        JPanel p = new JPanel();
        p.setBackground(color);
        p.setPreferredSize(new Dimension(w, h));
        return p;
    }
   
   private void cargarRegistrosDesdeExcel() {
    java.util.List<String> registros = Excel.obtenerRegistrosEmociones();
    
    for (int i = registros.size() - 1; i >= 0; i--) {
        modeloLista.addElement(registros.get(i));
    }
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
        java.awt.EventQueue.invokeLater(() -> new PantallaEmociones().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
