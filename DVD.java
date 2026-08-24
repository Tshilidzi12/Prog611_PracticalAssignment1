/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public class DVD extends LibraryItem{
    private int runTime;
    
    
    public DVD(String itemCode, String title,int runTime){
        super(itemCode,title);
        this.runTime=runTime;
    }
    
    public int getRunTime(){
        return runTime;
    }
    @Override 
     public  int getLoanPeriod(){
         return 7;
     }
    
    @Override
     public String getSummary(){
        return super.getSummary()+" Run Time"+runTime;
    }    
    
    

    
    
    
}
