/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ajedrez;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 *
 * @author X4VIER19
 */
public class Ajedrez {

    private static final Logger logger = Logger.getLogger(Ajedrez.class.getName());
    
    public static void main(String[] args) {
        
     
        try {
            UIManager.setLookAndFeel(new FlatMacDarkLaf());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al cargar FlatLaf", e);
        }

        // 2. DESPUÉS: Crear y mostrar la ventana
        java.awt.EventQueue.invokeLater(() -> {
            creditos cre = new creditos();
            cre.setVisible(true);
            cre.setLocationRelativeTo(null);
        });
    }
}
