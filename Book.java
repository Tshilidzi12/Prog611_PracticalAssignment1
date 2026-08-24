/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public class Book extends LibraryItem{
    private String author;
    
    public Book(String itemCode, String title,String author){
        super(itemCode,title);
        this.author=author;
    }
    
    public String getAuthor(){
        return author;
    }
    @Override 
     public  int getLoanPeriod(){
         return 21;
     }
    
    @Override
     public String getSummary(){
        return super.getSummary()+" Author"+author;
    }    
}
