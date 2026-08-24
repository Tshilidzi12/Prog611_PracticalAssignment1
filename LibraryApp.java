/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.libraryapp;

/**
 *
 * @author Ndala
 */
import java.util.Scanner;
public class LibraryApp {

    public static void main(String[] args) {
        
        Library lbry = new Library(50,50,50);
        Scanner scan = new Scanner(System.in);
        
       lbry.addItem(new Book("A001","The Uncharted Woods","Tshilidzi Ndalammbi"));
        Member m1= new Member("M001","Tshilidzi");
        lbry.addMember(m1);
        lbry.borrowItem("B001", m1);
        
        int choice;
        do{
            System.out.println("1. AddITems");
            System.out.println("2. AddMember");
            System.out.println("3. BorrowItem");
            System.out.println("4. PrintReport");
            System.out.println("0. Exit");
            
            System.out.println("Choose a option:");
            choice = scan.nextInt();
            scan.nextLine();
            
            switch(choice){
                case 1:
                    System.out.println("ItemCode:");
                    String code = scan.nextLine();
                    System.out.println("Title");
                    String title=scan.nextLine();
                    System.out.println("Author");
                    String author=scan.nextLine();
                    lbry.addItem(new Book(code,title,author));
                    break;
                    
                case 2:
                    System.out.println("Member ID:");
                    String id = scan.nextLine();
                    System.out.println("Name:");
                    String name=scan.nextLine();
                    lbry.addMember(new Member(id,name));
                    break;
                case 3:
                    System.out.println("Item code to borrow:");
                    String borrowCode =scan.nextLine();
                    lbry.borrowItem(borrowCode,m1);
                    break;
                case 4:
                    lbry.printReport();
                    break;
            }
        }while (choice !=0);
        scan.close();
    }
   
}
