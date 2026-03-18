/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tv_streaming;

import java.util.Scanner;
/**
 *
 * 
 */
public class Tv_streaming {
    static Scanner sc = new Scanner(System.in);
    static Series Tvseries = new Series();


    public static void main(String[] args) {
         
        
        System.out.println("LATEST SERIES - 2025");
        System.out.println("********************");
       
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String launch = sc.nextLine();
        
         boolean isProcessing = false;
         
         if (launch.equals("1")) {
    int option;

        do {
            menu();
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1: 
                    capture(); 
                    break;
                case 2: 
                    search(); 
                    break;
                case 3: 
                    update(); 
                    break;
                case 4: 
                    delete(); 
                    break;
                case 5: 
                    report(); 
                    break;
                case 6: 
                    System.out.println("Goodbye!");
                    break;
                default: System.out.println("Invalid option!");
            }

        } while (option != 6);
    }
}
static void menu() {
        System.out.println("\nLATEST SERIES - 2025");
        System.out.println("1. Capture a new series");
        System.out.println("2. Search for a series ");
        System.out.println("3. Update series age restriction");
        System.out.println("4. Delete a series");
        System.out.println("5. Print series report - 2025");
        System.out.println("6. Exit Application");
        System.out.print("Choice: ");
    }

    static void capture() {
         System.out.println("CAPTURE A NEW SERIES");
    System.out.println("*********************");

    System.out.print("\nEnter the series ID: ");
    String id = sc.nextLine();

    System.out.print("Enter the series name: ");
    String name = sc.nextLine();

    String age = getValidAge();

    
    System.out.print("Enter the number of episodes for " + name + ": ");
    String episodes = sc.nextLine();

    Tvseries.addSeries(new SeriesModel(id, name, age, episodes));

    System.out.println("Series processed successfully!!!");
    }

    static void search() {
    System.out.print("Enter Series ID to search: ");
    String id = sc.nextLine();

    SeriesModel sub = Tvseries.findSeries(id);

    if (sub != null) {
        System.out.println("\n" + sub);
    } else {
        System.out.println("Series with Series ID: " + id + " was not found!");
    }
}

    static void update() {
        System.out.print("Enter the series ID: ");
String id = sc.nextLine();

if (Tvseries.findSeries(id) == null) {
    System.out.println("Series with Series ID: " + id + " was not found!");
    return;
}

System.out.print("Enter the series Name: ");
String name = sc.nextLine();

String age = getValidAge();


System.out.print("Enter the number of episodes: ");
String ep = sc.nextLine();

Tvseries.updateSeries(id, name, age, ep);

System.out.println("Series updated successfully!");
    }

   static void delete() {
    System.out.print("Enter Series ID to delete: ");
    String id = sc.nextLine();

    SeriesModel sub = Tvseries.findSeries(id);

    if (sub == null) {
        System.out.println("Series with Series ID: " + id + " was not found!");
        return;
    }

   
    System.out.print("Are you sure you want to delete series with Series ID: " 
            + id + " from the system? Yes (y) to delete: ");

    String confirm = sc.nextLine();

    if (confirm.equalsIgnoreCase("y")) {
        Tvseries.deleteSeries(id);

        System.out.println("Series with Series ID: " + id + " was deleted!");
    } else {
        System.out.println("Delete cancelled.");
    }
}

    static void report() {
        if (Tvseries.getAllSeries().isEmpty()) {
            System.out.println("No series available.");
            return;
        }

        int i = 1;
        for (SeriesModel sub : Tvseries.getAllSeries()) {
            System.out.println("-----------------------");
            System.out.println("\nSeries " + i++);
            System.out.println("-----------------------");
            System.out.println(sub);
            System.out.println("------------------------");
        }
    }

    static String getValidAge() {
     while (true) {
            System.out.print("Enter Age Restriction: ");
            String age = sc.nextLine();

            if (!age.matches("\\d+")) {
                System.out.println("You have entered a incorrect age!!! please re-enter the series age>>");
                continue;
            }

            int num = Integer.parseInt(age);

            if (num >= 2 && num <= 18) {
                return age;
            } else {
                System.out.println("You have entered a incorrect age!!! \nplease re-enter the series age>>");
            }
        }
    }
}
