/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prog6112_practicalassignment;


import java.util.Scanner;
import java.util.ArrayList;
public class PROG6112_PracticalAssignment {
    static ArrayList<SeriesModel> seriesList = new ArrayList<>();
        static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        
        
        
        
        System.out.println("Latest Series-2025");
        System.out.println("******************");
        System.out.println("Enter (1)  to luanch menue or any other key to exit");
        
        String choice = input.nextLine();
        
        if (choice.equals("1")){
            showMenue(input);
        }else{
            System.out.println("Goodbye");
        }
        input.close();
        
       
            
        }
         public static void showMenue (Scanner input){
             int option=0;
             
             do{
                 
                 System.out.println("\n Please select one of the following options");
                 System.out.println("(1) Capture a new series ");
                 System.out.println("(2) Search for a series");
                 System.out.println("(3) update series age restricition" );
                 System.out.println("(4) Delet a series");
                 System.out.println("(5) Print series report-2025");
                 System.out.println("(6)(Exit Application)");
                 
                 option = Integer.parseInt(input.nextLine());
                 
                 switch(option){
                     case 1:
                         captureSeriesConsole();
                         break;
                     case 2:
                        searchSeriesConsole();
                         break;
                     case 3:
                         updateSeriesConsole();
                         break;
                     case 4:
                         deletSeriesConsole();
                     case 5:
                          printReport();
                     case 6:
                         System.out.println("Exiting application");
                         break;
                         default:
                         System.out.println("Invalid option selected try another");
                 }
                 
             
             }while(option!=6);
         }
             public static boolean isValidAge(String ageInput) {
        if (!isNumeric(ageInput)) {
            return false;
        }
        int ageValue = Integer.parseInt(ageInput);
        return ageValue >= 2 && ageValue <= 18;
    }

    public static void addSeries(String id, String name, String age, String episodes) {
        seriesList.add(new SeriesModel(id, name, age, episodes));
    }

    public static SeriesModel searchSeriesById(String id) {
        for (SeriesModel series : seriesList) {
            if (series.seriesId.equals(id)) {
                return series;
            }
        }
        return null;
    }

    public static boolean updateSeries(String id, String newName, String newAge, String newEpisodes) {
        SeriesModel found = searchSeriesById(id);
        if (found == null) {
            return false;
        }
        found.seriesName = newName;
        found.SeriesAge = newAge;
        found.seriesNumberOfEpisodes = newEpisodes;
        return true;
    }

    public static boolean deleteSeries(String id) {
        SeriesModel found = searchSeriesById(id);
        if (found == null) {
            return false;
        }
        seriesList.remove(found);
        return true;
    }
        public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }


    
         
         
         public static void captureSeriesConsole(){
             System.out.println("Enter series Id");
             String seriesId = input.nextLine();
             
             System.out.println("Enter series name");
             String seriesName=input.nextLine();
             
             
             String seriesAge="";
             System.out.println("Enter  the series age restriction:");
             while(true){
                 String ageInput=input.nextLine();
                         
                         if(isValidAge(seriesAge)){
                             break;
                            
                         }
                          System.out.println("Invalid age entered enter the age again");
                   }
             
             System.out.println("Enter the number of episodes for "+seriesName+":");
             String episodes = input.nextLine();
             
             addSeries(seriesId,seriesName,seriesAge,episodes);
             
             System.out.println("Series was proccessed successfully");
             System.out.println("Enter 1 to luanch main menue");
             input.nextLine();
         }
         //Search for a Series
         
         public static void searchSeriesConsole(){
             System.out.println("Enter Series id to search");
             String searchId = input.nextLine();
             System.out.println("  ");
             
             SeriesModel found = searchSeriesById(searchId);
            
             if (found !=null){
                 System.out.println("Series ID:"+found.seriesId);
                 System.out.println("Series name:"+found.seriesName);
                 System.out.println("Series reccomended age:"+found.SeriesAge);
                 System.out.println("Number of episodes:"+found.seriesNumberOfEpisodes);
             }else{
                 System.out.println("The series Id:"+searchId+" was not found");
             }
             System.out.println("----------------------------------");
             System.out.println("enter 1 to luanch menue");
             input.nextLine();
         }
         
         
         //update Series
         
         public static void updateSeriesConsole(){
             System.out.println("Enter the sries id you want to update");
             String updateId = input.nextLine();
             
             SeriesModel found=searchSeriesById(updateId);
             if (found== null){
                 System.out.println("Series id was not found");
             }else{
                 System.out.println("enter series name ");
                 String name= input.nextLine();
                 String age;
                 System.out.println("Enter age restriction");
                 while(true){
                     age = input.nextLine();
                     if(isValidAge(age))
                         break;
                     System.out.println("ou enterd the wrong series age");
                 }
                 
                 System.out.println("enter number of episodes ");
                 String episodes = input.nextLine();
                 
                 updateSeries(updateId,name,age,episodes);
                 System.out.println("Series updated successfuly");
             }
             
             System.out.println("enter 1 to luanch menue");
             input.nextLine();
                 
                 
              
             
             //delete series
         }  
         
         public static void deletSeriesConsole(){
             System.out.println("Enter series id to delete");
             
             String deleteId = input.nextLine();
              if (deleteSeries(deleteId)){
                  System.out.println("Series with ID"+deleteId+" Was deleted");
              }else{
                  System.out.println("Series id does not match an currrent sries");
              }
            
             System.out.println("Enter 1 to luanch the menue ");
             input.nextLine();
         }
         
         
         // print series report
         
         public static void printReport(){
             System.out.println("Series Reports");
             System.out.println("------------------------");
             if(seriesList.isEmpty()){
                 System.out.println("No series have been captured");
             }else{
                 for (SeriesModel series : seriesList){
                     System.out.println("Series ID:"+series.seriesId);
                     System.out.println("Series Name"+series.seriesName);
                     System.out.println("Series reccomended age:"+series.SeriesAge);
                     System.out.println("Number of episodes:"+series.seriesNumberOfEpisodes);
             }
         }
             System.out.println("Enter 1 to luanch menua");
             input.nextLine();
             
         }
}
