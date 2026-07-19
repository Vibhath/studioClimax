/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JTextField;

/**
 *
 * @author Vibhath
 */
public class Validation {

    /**
     * This method is used to validate integer values of text fields.
     * 
     * @param txt 
     */
    public static void validateInt(final JTextField txt) {
        txt.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (((c < '0') || (c > '9')) && (c != KeyEvent.VK_BACK_SPACE)) {  // && (c == KeyEvent.VK_BACK_SLASH)
                    e.consume();  // ignore event
                }
            }
        });
    }
    /**
     * 
     * This method is used to validate character values of text fields.
     * @param txt 
     */
    public static void validateChar(final JTextField txt) {
        txt.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (((c < 65) || (c > 90)) && ((c < 97) || (c > 122)) && (c != KeyEvent.VK_BACK_SPACE) && (c != KeyEvent.VK_SPACE)) {
                    e.consume();  // ignore event
                }
            }
        });
    }
    
    /**
     * This method is used to validate length of text fields.
     * 
     * @param txt
     * @param size 
     */
    public static void validatelength(final JTextField txt, final int size) {
        txt.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                String text = txt.getText();
                int length = text.length();
                if (length == size) {
                    e.consume();
                }
            }
        });

    }
}
