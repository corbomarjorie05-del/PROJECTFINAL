/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import model.Bill;
import model.BillManager;
import ui.MainForm;




/**
 *
 * @author User
 */
public class BillController {
   
    private final BillManager model;
    private MainForm view;

    public BillController(BillManager model) {
        this.model = model;
    }

    public void setView(MainForm view) {
        this.view = view;
    }

    public void handleAddTask(String description, String due) {
      
        if (description.trim().isEmpty() || due.trim().isEmpty()) {
            return;
        }
      
        Bill task = new Bill();
        task.setDescription(description);
        task.setDue(due);
      
        this.model.addTask(task);
      
        this.model.saveTasks();
   
        if (this.view != null) {
            this.view.refreshTaskList();
        }
    }

    public boolean handleDeleteTask(String id) {
       
        Bill bill = this.model.deleteTask(id);
        if (bill != null) {
            this.model.saveTasks(); 
    
            System.out.println("Deleted Task: " + bill.getDescription());
        
            if (this.view != null) {
                this.view.refreshTaskList();
            }
            return true;
        } else {
            System.out.println("Task not found");
            return false;
        }
    }

    public boolean handleUpdateTask(String id, String description, String due, String status) {
     
        if (description.trim().isEmpty() || due.trim().isEmpty()
                || status.trim().isEmpty()) {
            return false;
        }
     
      Bill bill = this.model.findTask(id);
      
        if (bill == null) {
            return false;
        }
      
        bill.setDescription(description);
        bill.setDue(due);
        bill.setStatus(status);
     
        this.model.saveTasks();
     
        if (this.view != null) {
            this.view.refreshTaskList();
        }
        return true;
    }

    public List<Bill> getAllTask() {
      
        Collection<Bill> tasksFromMap = this.model.findAll().values();
     
        ArrayList<Bill> billList = new ArrayList<>(tasksFromMap);
        return billList;
    }

   
    public Bill getBillDetails(String id) {
        return this.model.findTask(id);
    }
}

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    

    