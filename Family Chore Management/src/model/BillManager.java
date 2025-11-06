/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import util.IdGenerator;


public class BillManager {
  private HashMap<String, Bill> tasks;
    private final String FILE_PATH = "taskslist.ser";

    public BillManager() {
        tasks = new HashMap();
    }

   
    public void addTask(Bill task) {
   
        String s = task.getDue().substring(0, 4);
     
        String id = IdGenerator.generateId(Integer.parseInt(s));
     
        if (tasks != null) {
            while (tasks.containsKey(id)) {
                id = IdGenerator.generateId(Integer.parseInt(s));
            }
        }
        task.setBillNumber(id);
     
        tasks.put(id, task);
    }

  
    public Bill deleteTask(String id) {
  
        return tasks.remove(id);
    }

    public Bill findTask(String id) {
        return tasks.get(id);
    }

   
    public HashMap<String, Bill> findAll() {
        return tasks;
    }

    public void setTask(Bill bill){
     
        tasks.replace(bill.getBillNumber(), bill);
    }
 
    public void loadTasks() {
        FileInputStream fis = null;
        try {
            fis = new FileInputStream(FILE_PATH);
            try (ObjectInputStream ois = new ObjectInputStream(fis)) {
                Object readObj = ois.readObject();
                this.tasks = (HashMap<String, Bill>) readObj;
            }
            fis.close();
        } catch (IOException | ClassNotFoundException e) {
            Logger.getLogger(BillManager.class.getName()).log(Level.SEVERE, null, e);
        }
    }

    public int saveTasks() {
        FileOutputStream fos = null;
        int errorCode = 0; 
        try {
            fos = new FileOutputStream(this.FILE_PATH);
                  
            try ( ObjectOutputStream oos = new ObjectOutputStream(fos)) {
               
                oos.writeObject(tasks);
            }
            fos.close();
        } catch (IOException e) {
            errorCode = 1;
            Logger.getLogger(BillManager.class.getName()).log(Level.SEVERE, null, e);
        }
        return errorCode;
    }
}


   
    
    
    
    
    
    
    
    
    
    
    

