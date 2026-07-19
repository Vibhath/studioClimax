/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax;

import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

/**
 *
 * @author ADMIN
 */
   
public class GradientPanel extends JPanel{

   
 
    @Override
    protected void paintComponent(Graphics grphcs) {
        super.paintComponent(grphcs); //To change body of generated methods, choose Tools | Templates.
        Graphics2D gd = (Graphics2D) grphcs;
        gd.setPaint(new GradientPaint(0, 0, new Color(225,225,225)  , 0, this.getHeight(),new Color(111,111,111)));
        gd.fillRect(0, 0, this.getWidth(), this.getHeight());
    }

}    
//    
    

