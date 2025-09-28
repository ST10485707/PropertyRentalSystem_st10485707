/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.propertyrentalsystem;

/**
 * Property Rental Application - Main Entry Point
 * ----------------------------------------------
 * Coordinates complete property management system execution
 * Manages application lifecycle and user workflow
 * Handles system initialization and graceful termination
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 * 
 * 
 * /**
 * References:
 * -----------
 * Technical Documentation & Learning Resources:
 * - Oracle Java Documentation (2024). Java SE Development Kit 22 Documentation
 * - Bro Code (2024). Java Full Course for Beginners [YouTube Tutorial]. 
 *   Available at: https://www.youtube.com/watch?v=xk4_1vDrzzo
 * - Programming with Mosh (2024). Java Tutorial for Beginners [YouTube Series].
 *   Available at: https://www.youtube.com/watch?v=eIrMbAQSU34
 * - Amigoscode (2024). Java Full Course [YouTube Tutorial].
 *   Available at: https://www.youtube.com/watch?v=Qgl81fPcLc8
 * 
 * Testing & Development Resources:
 * - JUnit 5 User Guide (2024). JUnit Jupiter API Documentation
 * Available at: https://docs.junit.org/current/user-guide/)
 * - Java Programming Guides (2024). Object-Oriented Design Patterns
 * Available at: https://javadesignpatterns.com/blog/archive/2024/
 * - Software Testing Resources (2024). Unit Testing Methodologies
 * - NetBeans IDE Documentation (2024). Integrated Development Environment Guide
 * 
 * Educational Resources:
 * - W3Schools Java Tutorial (2024). Java Programming Concepts and Syntax
 * - GeeksforGeeks (2024). Java Programming Language Articles
 * - Stack Overflow (2024). Programming Community Problem Solutions
 * 
 * Note: This application was developed following object-oriented principles
 * and software engineering best practices for academic purposes.
 */

import java.util.Scanner;

public class PropertyRentalApplication {
    /**
     * Primary application entry point
     * Initializes system components and manages main execution loop
     */
    public static void main(String[] args) {
        Property propertyManager = new Property();
        Scanner scanner = propertyManager.getScanner();
        
        // Validate user intent before system initialization
        if (!propertyManager.displayInitialPrompt()) {
            System.out.println("Exiting application...");
            propertyManager.ExitPropertyApplication();
            return;
        }
        
        boolean running = true;
        
        // Main application execution controller
        while (running) {
            try {
                propertyManager.displayMenu();
                String choice = scanner.nextLine();
                
                // Route user selection to appropriate system operation
                switch (choice) {
                    case "1":
                        propertyManager.EnterProperty();
                        break;
                    case "2":
                        propertyManager.SearchProperty();
                        break;
                    case "3":
                        propertyManager.UpdateProperty();
                        break;
                    case "4":
                        propertyManager.DeleteProperty();
                        break;
                    case "5":
                        propertyManager.PropertyRentalReport();
                        break;
                    case "6":
                        propertyManager.ExitPropertyApplication();
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option! Please select 1-6.");
                }
                
                // Manage application flow control between operations
                if (running) {
                    System.out.print("\nEnter (1) to launch menu or any other key to exit: ");
                    String continueChoice = scanner.nextLine();
                    if (!continueChoice.equals("1")) {
                        running = false;
                        propertyManager.ExitPropertyApplication();
                    }
                }
                
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }
}