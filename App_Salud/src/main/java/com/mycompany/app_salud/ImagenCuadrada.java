/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.app_salud;

import java.awt.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.JPanel;


/**
 *
 * @author Leticia
 */
public class ImagenCuadrada extends JPanel {
    
        private BufferedImage imagen;

        public ImagenCuadrada(String path) {
            try {
                imagen = ImageIO.read(new File(path));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        public void cambiarImagen(String path) {
            try {
                imagen = ImageIO.read(new File(path));
                repaint();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (imagen != null) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                                     RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                int panelWidth = getWidth();
                int panelHeight = getHeight();
                int size = Math.min(panelWidth, panelHeight);
                int x = (panelWidth - size) / 2;
                int y = (panelHeight - size) / 2;
                g2d.drawImage(imagen, x, y, size, size, this);
            }
        }
    }
