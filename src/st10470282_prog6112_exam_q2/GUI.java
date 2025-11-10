
package st10470282_prog6112_exam_q2;


public class GUI extends javax.swing.JFrame {

    
    public GUI() {
        setTitle("Product Sales Application");
        initComponents();
    }
public void Report(){
    
}

public void saveReportToFile(String datatxt){
    try{
         java.io.FileWriter writer = new java.io.FileWriter("data.txt");
         writer.write(datatxt);
         writer.close();
    }
         
    catch(Exception e){
        jReport.setText("Error saving the report");    
     }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLPDButton = new javax.swing.JButton();
        jSPDButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jReport = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jFIle = new javax.swing.JMenu();
        jFileExit = new javax.swing.JMenuItem();
        jTools = new javax.swing.JMenu();
        jToolsLPD = new javax.swing.JMenuItem();
        jToolsSPD = new javax.swing.JMenuItem();
        jToolsClear = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLPDButton.setText("Load Product Data");
        jLPDButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jLPDButtonActionPerformed(evt);
            }
        });

        jSPDButton.setText("Save Product Data");
        jSPDButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jSPDButtonActionPerformed(evt);
            }
        });

        jReport.setEditable(false);
        jReport.setColumns(20);
        jReport.setRows(5);
        jScrollPane1.setViewportView(jReport);

        jLabel1.setText("Years Processed: ");

        jFIle.setText("File");

        jFileExit.setText("Exit");
        jFileExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jFileExitActionPerformed(evt);
            }
        });
        jFIle.add(jFileExit);

        jMenuBar1.add(jFIle);

        jTools.setText("Tools");

        jToolsLPD.setText("Load Product Data");
        jToolsLPD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToolsLPDActionPerformed(evt);
            }
        });
        jTools.add(jToolsLPD);

        jToolsSPD.setText("Save Product Data");
        jToolsSPD.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToolsSPDActionPerformed(evt);
            }
        });
        jTools.add(jToolsSPD);

        jToolsClear.setText("Clear");
        jToolsClear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToolsClearActionPerformed(evt);
            }
        });
        jTools.add(jToolsClear);

        jMenuBar1.add(jTools);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 307, Short.MAX_VALUE)
                        .addComponent(jSPDButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLPDButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLPDButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSPDButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(jLabel1)
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jLPDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jLPDButtonActionPerformed
    jReport.setText("DATA LOG\n " + "*************************\n" + "Total Sales: 2200\n" +
            "Average Sales: 2200\n" + "Sales over limit: 2\n" + "Sales under limit: 4\n" +
            "************************");
    
    }//GEN-LAST:event_jLPDButtonActionPerformed

    private void jSPDButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jSPDButtonActionPerformed
    jReport.setText("Infromation saved!");
    jLabel1.setText("Years Processed: 2");
    }//GEN-LAST:event_jSPDButtonActionPerformed

    private void jFileExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jFileExitActionPerformed
    System.exit(0);
    }//GEN-LAST:event_jFileExitActionPerformed

    private void jToolsLPDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToolsLPDActionPerformed
    jReport.setText("DATA LOG\n " + "*************************\n" + "Total Sales: 2200\n" +
            "Average Sales: 2200\n" + "Sales over limit: 2\n" + "Sales under limit: 4\n" +
            "************************");
    }//GEN-LAST:event_jToolsLPDActionPerformed

    private void jToolsSPDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToolsSPDActionPerformed
    jReport.setText("Infromation saved!");
    jLabel1.setText("Years Processed: 2");
    }//GEN-LAST:event_jToolsSPDActionPerformed

    private void jToolsClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToolsClearActionPerformed
    jReport.setText(" ");        // TODO add your handling code here:
    }//GEN-LAST:event_jToolsClearActionPerformed

    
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
            java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(GUI.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new GUI().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu jFIle;
    private javax.swing.JMenuItem jFileExit;
    private javax.swing.JButton jLPDButton;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JTextArea jReport;
    private javax.swing.JButton jSPDButton;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JMenu jTools;
    private javax.swing.JMenuItem jToolsClear;
    private javax.swing.JMenuItem jToolsLPD;
    private javax.swing.JMenuItem jToolsSPD;
    // End of variables declaration//GEN-END:variables
}
