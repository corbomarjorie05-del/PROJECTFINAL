/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import controller.BillController;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import model.BillManager;

/**
 *
 * @author User
 */
public class Main {
    public static void main(String[] args) {
    try {
 
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
     
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Error setting System Look and Feel", ex);
        }

  
       BillManager taskManager = new BillManager();
        taskManager.loadTasks();
      
        BillController controller = new BillController(taskManager);
        
       
        java.awt.EventQueue.invokeLater(() -> {

            MainForm view = new MainForm(controller); 
            
            controller.setView(view);                                  
          
            view.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                    taskManager.saveTasks();
                    System.exit(0);
                }
            });
            view.setVisible(true);
        });
        
        
        
        
    }
      
}
        
     
            
    

