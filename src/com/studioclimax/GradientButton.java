/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.studioclimax;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author Vibhath
 * 
 * This class is used to apply gradient colors for main navigation buttons.
 */
public final class GradientButton extends JButton{

    public String text;
    public JButton jButton;
    
    public GradientButton() {
    }

    /**
     * This is class constructor 
     * @param text
     * @param jButton 
     */
    public GradientButton(String text, JButton jButton) { 
        
        super("Gradient Button");
        setContentAreaFilled(false);
        setFocusPainted(false);
        setEnabled(true);
        setBorderPainted(true);      
        this.text = text;
        this.jButton = jButton;
    }
   
    /**
     * This method is used to paint main navigation buttons using two colors for gradient view. 
     * 
     * @param g 
     */
    @Override
    protected void paintComponent(Graphics g) {
       
        Graphics2D gd = (Graphics2D) g.create();
        gd.setPaint(new GradientPaint(0, 0, new Color(10,10,10)  , 0, this.getHeight(),new Color(102,102,102))); //0,169,224
        gd.fillRect(0, 0, this.getWidth(), this.getHeight());
        gd.setComposite(AlphaComposite.Clear); 
        gd.setColor(this.getForeground());
        gd.dispose();                                            
        super.paintComponent(g);                          
        
    }
    
    //        if(this.){
//            
//             Graphics2D g2 = (Graphics2D)g.create();
//            g2.setPaint(new GradientPaint(
//                    new Point(0, 0),                           //255,255,255   //0,169,224
//                    Color.WHITE,                               //63,191,225   //0,44,66
//                    new Point(0, getHeight()), 
//                    Color.PINK.darker()));
//            g2.fillRect(0, 0, getWidth(), getHeight());
//            g2.dispose();
//
//            super.paintComponent(g);
//        
//        }

    

    @Override
    public void addActionListener(ActionListener l) {
        super.addActionListener(l); //To change body of generated methods, choose Tools | Templates.
       
    }

    
    
    
    
}
