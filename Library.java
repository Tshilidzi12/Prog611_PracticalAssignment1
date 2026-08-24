/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
public class Library {
    private LibraryItem[] items;
    private Member[] members;
    private Loan[] loans;
    private int itemCount;
    private int memberCount;
    private int loanCount;
    
    
    public Library(int maxItems, int maxMembers, int maxLoans){
        items = new LibraryItem[maxItems];
        members = new Member[maxMembers];
        loans= new Loan[maxMembers];
        itemCount=0;
        memberCount=0;
        loanCount=0;
    }
    
    public void addItem(LibraryItem item){
        if (itemCount<items.length){
            items[itemCount]=item;
            itemCount++;
        }
    }
    public LibraryItem findItem(String itemCode){
        for (int i = 0; i < itemCount; i++) {
            if(items[i].getItemCode().equalsIgnoreCase(itemCode)){
                return items[i];
            }
            
        }
        return null;
    }
    
    public boolean borrowItem(String itemCode, Member member){
        LibraryItem item = findItem(itemCode);
        if (item != null && !item.isOnLoan()&& loanCount<loans.length){
            loans[loanCount]=new Loan(item,member);
            loanCount++;
            return true;
        }
        return false;
    }
    
    
    public void addMember(Member member){
        if (memberCount <members.length){
            members[memberCount]=member;
            memberCount++;
        }
    }
    
    public int countOverdueLoans(){
        int overdueCount=0;
        for (int i = 0; i <loanCount; i++) {
            if (loans[i].isOverdue()){
                overdueCount++;
            }
            
        }
        return overdueCount;
                
    }
    
    public double CalculateTotalFines(){
        double total =0.0;
        for (int i = 0; i <loanCount; i++) {
            total += loans[i].calculateFine();
            
        }
        return total;
    }
    
    public void printReport(){
        System.out.println("-------------------------");
        System.out.println("Librar Staus");
        System.out.println("---------------------------");
        
        System.out.println("ITems: "+itemCount);
                for (int i = 0; i < itemCount; i++) {
                    System.out.println(items[i].getSummary());
        }
                
                System.out.println("Avtive Loans: "+ loanCount);
                
                for (int i = 0; i <loanCount; i++) {
                    Loan loan = loans[i];
                    System.out.println(loan.getItem().getTitle()+loan.getMember().getName());
                    System.out.println("Days Borrowed:"+loan.getDaysBorrowed());
                    System.out.println("Overdue: "+ loan.isOverdue());
                    System.out.println("Fine R:"+loan.calculateFine());
            
        }
    }
    
    
}
