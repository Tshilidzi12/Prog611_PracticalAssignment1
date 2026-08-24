/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public class Member {
    
    private String memberId; 
    private String name;
    
    public Member(String memberId,String name){
        this.memberId=memberId;
        this.name=name;
    }
    
    public String getMemberId(){
        return memberId;
    }
     
    public String getName(){
        return name;
    }
    
    
}
