/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.studioclimax;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionListener;
import javax.swing.JButton;

/**
 *
 * @author Vibhath
 */
public final class GradientOptionButton extends JButton{

    public String text;
    public JButton jButton;
    
    public GradientOptionButton() {
    }

    
    public GradientOptionButton(String text, JButton jButton) { 
        
        super("Gradient Button");
        setContentAreaFilled(false);
        setFocusPainted(false);
        setEnabled(true);
        setBorderPainted(true);
        
        
        
        
        this.text = text;
        this.jButton = jButton;
    }


    
    
    @Override
    protected void paintComponent(Graphics g) {
       //To change body of generated methods, choose Tools | Templates.
        
        Graphics2D gd = (Graphics2D) g.create();
        gd.setPaint(new GradientPaint(0, 0, new Color(243,17,39)  , 0, this.getHeight(),new Color(10,10,10))); //0,169,224
        gd.fillRect(0, 0, this.getWidth(), this.getHeight());
        gd.setComposite(AlphaComposite.Clear); 
        gd.setColor(this.getForeground());
        gd.dispose();                                     //255,255,255   //0,169,224
        
        super.paintComponent(g);                          //63,191,225   //0,44,66   ///new   243 17 39
        
//        if(this.){
//            
//             Graphics2D g2 = (Graphics2D)g.create();
//            g2.setPaint(new GradientPaint(
//                    new Point(0, 0), 
//                    Color.WHITE, 
//                    new Point(0, getHeight()), 
//                    Color.PINK.darker()));
//            g2.fillRect(0, 0, getWidth(), getHeight());
//            g2.dispose();
//
//            super.paintComponent(g);
//        
//        }
    }

    

    @Override
    public void addActionListener(ActionListener l) {
        super.addActionListener(l); //To change body of generated methods, choose Tools | Templates.
       
    }

    
    
    
    
}
