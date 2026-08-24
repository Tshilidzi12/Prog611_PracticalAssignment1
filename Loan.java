/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public class Loan {
    private LibraryItem item;
    private Member member;
    private int daysBorrowed;
    
   
    
    public  Loan(LibraryItem item,Member member){
        this.item=item;
        this.member=member;
        this.daysBorrowed=0;
        item.setOnLoan(true);
                
    }
    
    public LibraryItem getItem(){
        return item;
    }
    
    public Member getMember(){
        return member;
    }
    
    public int getDaysBorrowed(){
        return daysBorrowed;
    }
    
    public void setDaysBorrowed(int days){
        this.daysBorrowed=days;
    }
    
    
    public boolean isOverdue(){
        return daysBorrowed>item.getLoanPeriod();
    }
    
    public double calculateFine(){
        if (!isOverdue()) 
            return 0.0;
        int daysLate = daysBorrowed-item.getLoanPeriod();
        return daysLate*2.50;
    }
    
}
