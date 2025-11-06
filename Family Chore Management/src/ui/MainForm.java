/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import controller.BillController;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.UIManager;
import model.Bill;
/**
 *
 * @author User
 */
public class MainForm extends javax.swing.JFrame {
    
       public MainForm(BillController controller) {
        this.controller = controller;
        this.tableModel = new BillTableModel();
                
        initComponents();
        setUpDefaultDisplay();
        
        setupListTable();
        setUpRowSelectionListener();        
        
        refreshTaskList();
        
    }
        
    private void setUpDefaultDisplay(){
       
        this.jlblStatus.setVisible(false);
        this.jlblDateCreated.setVisible(false);
        this.jTextFieldStatus.setVisible(false);
        this.jTextFieldCreated.setVisible(false);
        this.jTextFieldStatus.setText("");
        this.jTextFieldCreated.setText("");
        this.jTextAreaDescription.setText("");
        this.jTextFieldDue.setText("");
        
      
        this.jButtonDelete.setEnabled(false);
       
        this.saveMode = "ADD";
    }
    
    private void setupListTable() {
     
        jTableListOfBills.setModel(tableModel);
      
        jTableListOfBills.getTableHeader().setReorderingAllowed(false);
     
        jTableListOfBills.setAutoCreateColumnsFromModel(true);
      
        jTableListOfBills.createDefaultColumnsFromModel();
        setupTableColumnWidths();
    }
    
    public void refreshTaskList(){
        String savedSelectedId = this.selectedTaskId;
        System.out.println("Selected task  id:" + savedSelectedId);
                
        List<Bill> bills = controller.getAllTask();
        for (Bill bill : bills) {
            System.out.println(bill);
        }
       
        this.tableModel.setBill(bills);
        
        if (savedSelectedId != null) {
            int newModelRow = -1;
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                if (savedSelectedId.equals(tableModel.getBillNumber(i))) {
                    newModelRow = i;
                    break;
                }
            }
            if (newModelRow != -1) {
                int newTableRow = jTableListOfBills.convertRowIndexToView(newModelRow);
                jTableListOfBills.setRowSelectionInterval(newTableRow, newTableRow);                
            } else {
                this.selectedTaskId = null;
                setUpDefaultDisplay();
            }
        }
    }
    
    private void setupTableColumnWidths(){
       
        javax.swing.table.TableColumnModel columnModel = jTableListOfBills.getColumnModel();

      
        columnModel.getColumn(0).setPreferredWidth(70);
    
        columnModel.getColumn(0).setMaxWidth(70);
        columnModel.getColumn(0).setMinWidth(70);

   
        columnModel.getColumn(1).setPreferredWidth(200);
        
     
        columnModel.getColumn(2).setPreferredWidth(70);
        columnModel.getColumn(2).setMaxWidth(70); 
        columnModel.getColumn(2).setMinWidth(70);
        
       
        columnModel.getColumn(3).setPreferredWidth(70);
        columnModel.getColumn(3).setMaxWidth(70); 
        columnModel.getColumn(3).setMinWidth(70);
    
   
        columnModel.getColumn(4).setPreferredWidth(50);
        columnModel.getColumn(4).setMaxWidth(70); 
        columnModel.getColumn(4).setMinWidth(50);
    
     
        jTableListOfBills.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_LAST_COLUMN);
     
    }
    
    private void setUpRowSelectionListener(){
        jTableListOfBills.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTableListOfBills.getSelectedRow();
                //if row is selected
                if (selectedRow != -1) {
                    int modelRow = jTableListOfBills.convertRowIndexToModel(selectedRow);
                    String BillNumber = this.tableModel.getBillNumber(modelRow);
                   Bill selectedTask = controller.getBillDetails(BillNumber);
                    displaySelectedTask(selectedTask);
                }
            } else {
                setUpDefaultDisplay();
            }
        });        
    }
    
    private void displaySelectedTask(Bill bill){
        this.jTextAreaDescription.setText(bill.getDescription());
        this.jTextFieldDue.setText(bill.getDue());
        this.selectedTaskId = bill.getBillNumber();
        this.jTextFieldStatus.setText(bill.getStatus());
        this.jTextFieldCreated.setText(bill.getDateCreated());
        
      
        this.jlblStatus.setVisible(true);
        this.jlblDateCreated.setVisible(true);
        this.jTextFieldCreated.setVisible(true);
        this.jTextFieldStatus.setVisible(true);
        
     
        this.jButtonDelete.setEnabled(true);
     
        this.saveMode = "UPDATE";
        System.out.println("SaveMode:" + saveMode);
    }
    
    private void addTask(){
    
        String desc = this.jTextAreaDescription.getText();
        String due = this.jTextFieldDue.getText();
        String status = this.jTextFieldStatus.getText();
        boolean success = false;
       
        if (this.saveMode.equalsIgnoreCase("ADD")) {
            if (desc.trim().isEmpty() || due.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "All Fields are required", "Add Task", 0);
                return;
            }
         
            controller.handleAddTask(desc, due);
            success = true;
            JOptionPane.showMessageDialog(this, "Task Successfully added", "Add Task", 1);
        } else if(this.saveMode.equalsIgnoreCase("UPDATE")){
            boolean res = controller.handleUpdateTask(this.selectedTaskId, desc, due, status);
            if (res) {
                JOptionPane.showMessageDialog(this, "Task Successfully Updated", "Update Task", 1);
                success = true;
            } else {
                JOptionPane.showMessageDialog(this, "An error occured while updating task", "Update Task", 0);
            }
        }     
        
    
        if (success) {
            this.jTableListOfBills.clearSelection();
            setUpDefaultDisplay();
            this.selectedTaskId = null;
        }       
    }
    
    private void deleteTask(){
        if (this.selectedTaskId != null) {
            int confirmDeletion = JOptionPane.showConfirmDialog(
                    this, 
                    "Are you sure you want to delete this Task? This cannot be undone.",
                    "Confirm Task Deletion", 
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);
           
            if (confirmDeletion == JOptionPane.YES_OPTION) {
                boolean success = controller.handleDeleteTask(this.selectedTaskId);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Task Successfully Deleted", "Task Deletion", 1);
                 
                    this.jTableListOfBills.clearSelection();
                } else { 
                    JOptionPane.showMessageDialog(this, "An error occured while deleting the task", "Task Deletion", 0);
                }
            } else {
              
            }
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLayeredPane1 = new javax.swing.JLayeredPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableListOfBills = new javax.swing.JTable();
        jLayeredPane2 = new javax.swing.JLayeredPane();
        jlblDateCreated = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldCreated = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextFieldDue = new javax.swing.JTextField();
        jlblStatus = new javax.swing.JLabel();
        jTextFieldStatus = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextAreaDescription = new javax.swing.JTextArea();
        jButtonSave = new javax.swing.JButton();
        jButtonDelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 204, 204));
        setResizable(false);
        setSize(new java.awt.Dimension(800, 600));

        jLabel1.setBackground(new java.awt.Color(0, 0, 0));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 255));
        jLabel1.setText("                             Bill Payment Schedule");
        jLabel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(204, 51, 0))); // NOI18N
        jLabel1.setPreferredSize(new java.awt.Dimension(800, 600));

        jLayeredPane1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "List of Bills", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(153, 153, 255))); // NOI18N

        jTableListOfBills.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(255, 0, 255))); // NOI18N
        jTableListOfBills.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTableListOfBills.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTableListOfBills);

        jLayeredPane1.setLayer(jScrollPane1, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout jLayeredPane1Layout = new javax.swing.GroupLayout(jLayeredPane1);
        jLayeredPane1.setLayout(jLayeredPane1Layout);
        jLayeredPane1Layout.setHorizontalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jLayeredPane1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 339, Short.MAX_VALUE)
                .addContainerGap())
        );
        jLayeredPane1Layout.setVerticalGroup(
            jLayeredPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jLayeredPane1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLayeredPane2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Bills Info", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12), new java.awt.Color(153, 153, 255))); // NOI18N

        jlblDateCreated.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblDateCreated.setForeground(new java.awt.Color(153, 153, 255));
        jlblDateCreated.setText("Date Created");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(153, 153, 255));
        jLabel2.setText("Description");

        jTextFieldCreated.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldCreatedActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 153, 255));
        jLabel5.setText("Due Date");

        jlblStatus.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlblStatus.setForeground(new java.awt.Color(153, 153, 255));
        jlblStatus.setText("Status");

        jTextFieldStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldStatusActionPerformed(evt);
            }
        });

        jTextAreaDescription.setColumns(20);
        jTextAreaDescription.setRows(5);
        jScrollPane2.setViewportView(jTextAreaDescription);

        jLayeredPane2.setLayer(jlblDateCreated, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jLabel2, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jTextFieldCreated, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jLabel5, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jTextFieldDue, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jlblStatus, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jTextFieldStatus, javax.swing.JLayeredPane.DEFAULT_LAYER);
        jLayeredPane2.setLayer(jScrollPane2, javax.swing.JLayeredPane.DEFAULT_LAYER);

        javax.swing.GroupLayout jLayeredPane2Layout = new javax.swing.GroupLayout(jLayeredPane2);
        jLayeredPane2.setLayout(jLayeredPane2Layout);
        jLayeredPane2Layout.setHorizontalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jLayeredPane2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTextFieldStatus, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextFieldCreated, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jTextFieldDue)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 313, Short.MAX_VALUE)
                    .addGroup(jLayeredPane2Layout.createSequentialGroup()
                        .addGroup(jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jlblDateCreated, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jlblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jLayeredPane2Layout.setVerticalGroup(
            jLayeredPane2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jLayeredPane2Layout.createSequentialGroup()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 24, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldDue, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addComponent(jlblDateCreated, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldCreated, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jlblStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextFieldStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(58, 58, 58))
        );

        jButtonSave.setForeground(new java.awt.Color(0, 0, 0));
        jButtonSave.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Save Bills", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 24), new java.awt.Color(0, 0, 0))); // NOI18N
        jButtonSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonSaveActionPerformed(evt);
            }
        });

        jButtonDelete.setForeground(new java.awt.Color(153, 153, 255));
        jButtonDelete.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Delete Bills", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 24), new java.awt.Color(0, 0, 0))); // NOI18N
        jButtonDelete.setOpaque(true);
        jButtonDelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDeleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLayeredPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jButtonDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLayeredPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonSave, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 637, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(50, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLayeredPane1)
                    .addComponent(jLayeredPane2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButtonDelete)
                    .addComponent(jButtonSave))
                .addContainerGap(64, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonSaveActionPerformed
         System.out.println("Button Clicked");
        addTask();
    }//GEN-LAST:event_jButtonSaveActionPerformed

    private void jButtonDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDeleteActionPerformed
         System.out.println("Delete is clicked!");
        deleteTask();
    }//GEN-LAST:event_jButtonDeleteActionPerformed

    private void jTextFieldStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldStatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldStatusActionPerformed

    private void jTextFieldCreatedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldCreatedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldCreatedActionPerformed
//
//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String args[]) {
//        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>
//
//        /* Create and display the form */
//        java.awt.EventQueue.invokeLater(() -> new MainForm().setVisible(true));
//    }

    private BillController controller;
    private BillTableModel tableModel;
    private String selectedTaskId;
    private String saveMode;
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDelete;
    private javax.swing.JButton jButtonSave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLayeredPane jLayeredPane1;
    private javax.swing.JLayeredPane jLayeredPane2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTableListOfBills;
    private javax.swing.JTextArea jTextAreaDescription;
    private javax.swing.JTextField jTextFieldCreated;
    private javax.swing.JTextField jTextFieldDue;
    private javax.swing.JTextField jTextFieldStatus;
    private javax.swing.JLabel jlblDateCreated;
    private javax.swing.JLabel jlblStatus;
    // End of variables declaration//GEN-END:variables
}
