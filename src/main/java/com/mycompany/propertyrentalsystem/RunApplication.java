/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Road Construction Application - Main Execution Class
 * ----------------------------------------------------
 * Serves as entry point for road construction reporting system
 * Manages user interaction and data collection process
 * Coordinates report generation and output presentation
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */


import java.util.Scanner;

public class RunApplication {
    /**
     * Primary execution point for road construction application
     * Handles user input collection and report generation workflow
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Collect geographical data from user
        System.out.print("Enter the city for road construction: ");
        String city = scanner.nextLine();
        
        // Gather quantitative construction data
        System.out.print("Enter the total road construction for " + city + ": ");
        int roadsConstructed = scanner.nextInt();
        
        // Generate and display comprehensive construction report
        RoadConstructionReport report = new RoadConstructionReport(city, roadsConstructed);
        report.printRoadsConstructedReport();
        
        scanner.close();
    }
}
