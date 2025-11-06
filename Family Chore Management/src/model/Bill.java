/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.time.LocalDate;



/**
 *
 * @author User
 */
public class Bill  implements Serializable{
    private String BillNumber ;
    private String Description ;
    private String dateCreated;
    private String Due  ;
    private String Date;
    private String Status;
   
private static final long serialVersionUID = 1L;

    public Bill() {
        this.Status = "Pending";
        setDateCreated();
    }

    public String getBillNumber() {
        return BillNumber;
    }

    public void setBillNumber(String BillNumber) {
        this.BillNumber = BillNumber;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String Description) {
        this.Description = Description;
    }

    public String getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated() {
         LocalDate now = LocalDate.now();
         this.dateCreated = now.toString();
    }

    public String getDue() {
        return Due;
    }

    public void setDue(String Due) {
        this.Due = Due;
    }

    public String getDate() {
        return Date;
    }

    public void setDate(String Date) {
        this.Date = Date;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String Status) {
        this.Status = Status;
    }

    @Override
    public String toString() {
        return "Bill{" + "BillNumber=" + BillNumber + ", Description=" + Description + ", datecreated=" + dateCreated + ", Due=" + Due + ", Date=" + Date + ", Status=" + Status + '}';
    }

  
}
