package com.maintenance.view;

import com.maintenance.dao.MachineDAO;
import com.maintenance.repository.MachineDAOImpl;
import com.maintenance.model.Machine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MachineForm extends javax.swing.JInternalFrame {
    private MachineDAO machineDAO = new MachineDAOImpl();
    private DefaultTableModel model;

    public MachineForm() {
        initComponents();
        initCombo();
        initTable();
        loadTable();
    }

    private void initCombo() {
        comboType.addItem("PC");
        comboType.addItem("Imprimante");
        comboType.addItem("Serveur");

        comboEtat.addItem("En panne");
        comboEtat.addItem("En marche");
        comboEtat.addItem("Maintenance");
    }

    private void initTable() {
        model = new DefaultTableModel();
        model.setColumnIdentifiers(new Object[]{
                "ID", "Référence", "Type", "État"
        });
        tableMachine.setModel(model);
    }

    private void loadTable() {
        model.setRowCount(0);
        List<Machine> list = machineDAO.findAll();

        for (Machine m : list) {
            model.addRow(new Object[]{
                    m.getId(),
                    m.getReference(),
                    m.getType(),
                    m.getEtat()
            });
        }
    }
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelMachines = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtReference = new javax.swing.JTextField();
        comboType = new javax.swing.JComboBox();
        comboEtat = new javax.swing.JComboBox();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnAjouter = new javax.swing.JButton();
        btnModifier = new javax.swing.JButton();
        btnSupprimer = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableMachine = new javax.swing.JTable();

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);

        panelMachines.setBackground(new java.awt.Color(255, 102, 102));
        panelMachines.setBorder(javax.swing.BorderFactory.createTitledBorder("Machine ajoutée"));

        jLabel1.setText("Référence");

        txtReference.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReferenceActionPerformed(evt);
            }
        });

        comboType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboTypeActionPerformed(evt);
            }
        });

        jLabel2.setText("Type");

        jLabel3.setText("État");

        btnAjouter.setText("Ajouter");
        btnAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterActionPerformed(evt);
            }
        });

        btnModifier.setText("Modifier");
        btnModifier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModifierActionPerformed(evt);
            }
        });

        btnSupprimer.setText("Supprimer");
        btnSupprimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSupprimerActionPerformed(evt);
            }
        });

        tableMachine.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        tableMachine.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Référence", "Type", "état"
            }
        ));
        tableMachine.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tableInterventionMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tableMachine);

        javax.swing.GroupLayout panelMachinesLayout = new javax.swing.GroupLayout(panelMachines);
        panelMachines.setLayout(panelMachinesLayout);
        panelMachinesLayout.setHorizontalGroup(
            panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMachinesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(comboEtat, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(comboType, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(50, 50, 50)
                        .addComponent(txtReference, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(550, 550, 550)
                .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSupprimer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnModifier, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAjouter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(panelMachinesLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1147, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 38, Short.MAX_VALUE))
        );
        panelMachinesLayout.setVerticalGroup(
            panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelMachinesLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtReference, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAjouter))
                    .addComponent(jLabel1))
                .addGap(27, 27, 27)
                .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jLabel2))
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(comboType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnModifier))))
                .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(comboEtat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelMachinesLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(panelMachinesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnSupprimer)
                            .addComponent(jLabel3))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 222, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMachines, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMachines, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtReferenceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReferenceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtReferenceActionPerformed

    private void comboTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboTypeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboTypeActionPerformed

    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
Machine m = new Machine(
            txtReference.getText(),
            comboType.getSelectedItem().toString(),
            comboEtat.getSelectedItem().toString()
    );

    machineDAO.create(m);   

    loadTable();

    JOptionPane.showMessageDialog(this, "Machine ajoutée !");
    if (txtReference.getText().isEmpty()) {
    JOptionPane.showMessageDialog(this, "Reference obligatoire !");
    return;
}
// TODO add your handling code here:
    }//GEN-LAST:event_btnAjouterActionPerformed

    private void btnSupprimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSupprimerActionPerformed
int row = tableMachine.getSelectedRow();

    if (row != -1) {
        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        machineDAO.delete(id);
        loadTable();
        JOptionPane.showMessageDialog(this, "Machine supprimée !");
    }
    // TODO add your handling code here:
    }//GEN-LAST:event_btnSupprimerActionPerformed

    private void btnModifierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModifierActionPerformed
int row = tableMachine.getSelectedRow();

    if (row != -1) {
        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        Machine m = new Machine(
                id,
                txtReference.getText(),
                comboType.getSelectedItem().toString(),
                comboEtat.getSelectedItem().toString()
        );

        machineDAO.update(m);
        loadTable();

        JOptionPane.showMessageDialog(this, "Machine modifiée !");
    }
    // TODO add your handling code here:
    }//GEN-LAST:event_btnModifierActionPerformed

    private void tableInterventionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableInterventionMouseClicked
int row = tableMachine.getSelectedRow();

    txtReference.setText(model.getValueAt(row, 1).toString());
    comboType.setSelectedItem(model.getValueAt(row, 2).toString());
    comboEtat.setSelectedItem(model.getValueAt(row, 3).toString());        // TODO add your handling code here:
    }//GEN-LAST:event_tableInterventionMouseClicked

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
            java.util.logging.Logger.getLogger(MachineForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MachineForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MachineForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MachineForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MachineForm().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjouter;
    private javax.swing.JButton btnModifier;
    private javax.swing.JButton btnSupprimer;
    private javax.swing.JComboBox comboEtat;
    private javax.swing.JComboBox comboType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelMachines;
    private javax.swing.JTable tableMachine;
    private javax.swing.JTextField txtReference;
    // End of variables declaration//GEN-END:variables
}
