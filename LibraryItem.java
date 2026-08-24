/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public abstract class  LibraryItem {
    private String itemCode;
    private String title;
    private boolean onLoan;
    
    
    public LibraryItem(String itemCode, String title){
        this.itemCode=itemCode;
        this.title=title;
        this.onLoan=false;
    }
     public void setOnLoan(boolean onLoan){
        this.onLoan=onLoan;
    }
    
    public String getItemCode(){
        return itemCode;
    }
    
    public String getTitle(){
        return title;
    }
    
    public boolean isOnLoan(){
        return onLoan;
    }
    
    public abstract int getLoanPeriod();
    
    public String getSummary(){
        return itemCode+" "+title+" "+(onLoan ? "On Loan ": "Available");
    }    
    
}
