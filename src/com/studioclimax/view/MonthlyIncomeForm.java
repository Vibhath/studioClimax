/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.studioclimax.view;

import com.studioclimax.controller.InstalmentContoller;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;

/**
 *
 * @author Vibhath
 */
public class MonthlyIncomeForm extends javax.swing.JDialog {

    NumberFormat format = NumberFormat.getInstance();
    boolean readNextRecord = true;
    private boolean IsValid = false;
    private String year;

    public MonthlyIncomeForm(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        format.setMinimumIntegerDigits(2);
        setLocationRelativeTo(null);
        genChart(6);

    }

    private String getMonthName(String month) {
        int parseInt = Integer.parseInt(month);
        String monthString = new DateFormatSymbols().getMonths()[parseInt - 1];
        return monthString;
    }
    /**
     * This method is used to create bar charts for monthly income
     * 
     * 
     */
    private void showBarChart() {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        class Data {

            int value;
            String type;
            String month;
        }

        ArrayList<Data> datas = new ArrayList<>();
        for (Data data : datas) {

        }
        
        dataset.addValue(3.0, "Total", "Month 1");
        dataset.addValue(6.0, "Total", "Month 2");

        JFreeChart chart = ChartFactory.createBarChart3D("Monthly Income", // chart title 
                "Category", /*domain axis label*/
                "Value", /* range axis label*/
                dataset, /* data*/
                PlotOrientation.VERTICAL, /* orientation*/
                true, /* include legend*/
                true, /*tooltips*/
                false /*URLs*/
        );

        ChartPanel chartPanel = new ChartPanel(chart, false);
        chartPanel.setSize(chartLoadPanel.getSize());
        chartLoadPanel.add(chartPanel);
        chartLoadPanel.validate();
    }

    public void genChart(int noOfMonth) {
        try {
            Calendar cal = generateStartDate(noOfMonth);
            int get = cal.get(Calendar.MONTH);
            if (get == 0) {
                get = 12;
            }
            String startDate = cal.get(Calendar.YEAR) + "-" + format.format(get) + "-01";//2014-09-04

            //String startDate = cal.get(Calendar.YEAR) + "-" + cal.get(Calendar.MONTH) + "-01";//2014-09-04
            ResultSet rs = InstalmentContoller.getChartData(startDate);
            ArrayList<String> al = new ArrayList();
//            while(rs.next()){
//                String name = rs.getString(3);
//                al.add(name);
//            }

//            for (int i = 0; i < al.size(); i++) {
//                System.out.println("Vibhath "+al.get(i));
//            }
            int startMonth = get;

            //int startMonth = Integer.parseInt(format.format(cal.get(Calendar.MONTH)));
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();
            if (rs != null) {
                int size = 0;
//                rs.beforeFirst();
//                rs.last();
//                size = rs.getRow();
                //System.out.println("SIZEEE "+size);

                for (int i = 0; i <= noOfMonth; i++) { //noOfMonth
                    //startMonth =6;

                    //System.out.println("WAS NULL "+rs.wasNull());
                    System.out.println("SM " + startMonth);
                    //System.out.println("GetMonth "+(rs.getInt("Month")));
                    String monthName = "";
                    Double monthlyIncome = 0.0;
                    try {
                        if (size == 1 && readNextRecord) {
                            rs.first();
                            System.out.println("IF......................");

                        } else if (readNextRecord) {
                            IsValid = rs.next();
                            System.out.println("ELSE IF " + IsValid);

                        }
                        readNextRecord = false;
                        //System.out.println("GetMonth "+(rs.getInt("Month")));
                        //System.out.println("MONTH "+rs.getInt("Month"));
                        System.out.println("StartMonth " + startMonth);

                        if (IsValid) {
                            
                            if (rs.getInt("Month") == startMonth) {
                                System.out.println("Helloooooooooooooooo");
                                String monthName1 = getMonthName(rs.getString("Month"));
                                year = rs.getString("Year");
                                monthName = rs.getString("Year") + "-" + monthName1;
                                monthlyIncome = rs.getDouble("totalIncome");
                                readNextRecord = true;
                                IsValid = false;

                            } else {
                                String monthString = new DateFormatSymbols().getMonths()[startMonth - 1];
                                monthName = year + "-" + monthString;
                                monthlyIncome = 0.0;
                            }
                        } else {
                            String monthString = new DateFormatSymbols().getMonths()[startMonth - 1];
                            monthName = year + "-" + monthString;;
                            System.out.println("BBBB " + monthString);
                            monthlyIncome = 0.0;
                            readNextRecord = true;
                        }

                        if (startMonth == 12) {

                            startMonth = 1;

                        } else {

                            startMonth++;
                        }

                        //addToChart (monthName,monthlyIncome);
                        //System.out.println("Income "+monthlyIncome+"---"+"Month "+monthName);
                        dataset.addValue(monthlyIncome, "Income", monthName);
                    } catch (SQLException ex) {
                        JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
                        Logger.getLogger(MonthlyIncomeForm.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Empty Database", "InFo", 0);
            }

            JFreeChart chart = ChartFactory.createBarChart3D("Monthly Income", // chart title 
                    "Month", /*domain axis label*/
                    "Value", /* range axis label*/
                    dataset, /* data*/
                    PlotOrientation.VERTICAL, /* orientation*/
                    true, /* include legend*/
                    true, /*tooltips*/
                    false /*URLs*/
            );

            //ChartFactory.createS
            ChartPanel chartPanel = new ChartPanel(chart, false);//jpanal
            chartPanel.setSize(chartLoadPanel.getSize());
            chartLoadPanel.add(chartPanel);
            chartLoadPanel.validate();

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(MonthlyIncomeForm.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            JOptionPane.showMessageDialog(this, "" + ex.getMessage() + "", "Error", 0);
            Logger.getLogger(MonthlyIncomeForm.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private Calendar generateStartDate(int noOfMonth) {
        int minusMonths = noOfMonth * -1;
        System.out.println("MM " + minusMonths);
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.MONTH, minusMonths);
        cal.roll(Calendar.MONTH, true);
        System.out.println("CAL " + cal.get(Calendar.MONTH));

        return cal;

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        chartLoadPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Exo 2.0", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 0, 51));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Income");
        jPanel3.add(jLabel1);

        javax.swing.GroupLayout chartLoadPanelLayout = new javax.swing.GroupLayout(chartLoadPanel);
        chartLoadPanel.setLayout(chartLoadPanelLayout);
        chartLoadPanelLayout.setHorizontalGroup(
            chartLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        chartLoadPanelLayout.setVerticalGroup(
            chartLoadPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 611, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 1178, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(chartLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(chartLoadPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MonthlyIncomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MonthlyIncomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MonthlyIncomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MonthlyIncomeForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                MonthlyIncomeForm dialog = new MonthlyIncomeForm(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel chartLoadPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel3;
    // End of variables declaration//GEN-END:variables
}
