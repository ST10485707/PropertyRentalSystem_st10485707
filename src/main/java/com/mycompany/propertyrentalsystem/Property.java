/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Property Rental Management System - Core Business Logic
 * ------------------------------------------------------
 * Implements complete property management functionality
 * Handles data persistence, validation, and business operations
 * Provides user interface coordination and error handling
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Property {
    // Central repository for all managed rental properties
    private ArrayList<PropertyModel> properties;
    // Input handler for user interaction throughout application
    private Scanner scanner;
    
    /**
     * Initializes system with empty data store
     * Prepares application for user interaction
     */
    public Property() {
        properties = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    /**
     * Constructs system with predefined property data
     * Enables testing and data persistence scenarios
     */
    public Property(ArrayList<PropertyModel> initialProperties) {
        this.properties = new ArrayList<>(initialProperties);
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Provides secure access to property collection
     * Maintains data encapsulation while allowing access
     */
    public ArrayList<PropertyModel> getProperties() {
        return new ArrayList<>(properties);
    }
    
    /**
     * Configures input source for system operations
     * Enables testing with custom input streams
     */
    public void setScanner(Scanner scanner) {
        this.scanner = scanner;
    }
    
    /**
     * Presents main application navigation interface
     * Displays all available system operations to user
     */
    public void displayMenu() {
        System.out.println("\nPROPERTY RENTALS - 2025");
        System.out.println("**********************************************");
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Enter new property.");
        System.out.println("(2) Search for property.");
        System.out.println("(3) Update property");
        System.out.println("(4) Delete a property.");
        System.out.println("(5) Print property report - 2025");
        System.out.println("(6) Exit Application.");
        System.out.print("Enter your choice: ");
    }
    
    /**
     * Handles initial application access control
     * Determines if user proceeds to main interface
     */
    public boolean displayInitialPrompt() {
        System.out.println("PROPERTY RENTALS - 2025");
        System.out.println("**********************************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String choice = scanner.nextLine();
        return choice.equals("1");
    }
    
    /**
     * Processes new property registration with validation
     * Ensures data integrity and business rule compliance
     */
    public boolean EnterProperty(String propertyId, String address, double rentalAmount, String agentName) {
        if (findPropertyById(propertyId) != null) {
            System.out.println("Error: Property ID already exists!");
            return false;
        }
        
        if (!validateRentalAmount(rentalAmount)) {
            return false;
        }
        
        PropertyModel newProperty = new PropertyModel(propertyId, address, rentalAmount, agentName);
        properties.add(newProperty);
        System.out.println("\nNew property processed successfully!!!");
        return true;
    }
    
    /**
     * Captures property data through user interface
     * Guides user through complete property registration process
     */
    public void EnterProperty() {
        System.out.println("\nEnter a new property for rental");
        System.out.println("......");
        System.out.print("Enter the property id: ");
        String propertyId = scanner.nextLine();
        System.out.print("Enter the property address: ");
        String address = scanner.nextLine();
        
        double rentalAmount = PropertyAmountValidation();
        if (rentalAmount == -1) return;
        
        System.out.print("Enter the property agent: ");
        String agentName = scanner.nextLine();
        
        EnterProperty(propertyId, address, rentalAmount, agentName);
    }
    
    /**
     * Locates property by unique identifier
     * Returns complete property data when found
     */
    public PropertyModel SearchProperty(String propertyId) {
        return findPropertyById(propertyId);
    }
    
    /**
     * Executes property search through user interface
     * Presents search results in standardized format
     */
    public void SearchProperty() {
        System.out.print("\nEnter the property id to search: ");
        String searchId = scanner.nextLine();
        PropertyModel foundProperty = SearchProperty(searchId);
        
        if (foundProperty != null) {
            System.out.println("......");
            System.out.println("PROPERTY ID: " + foundProperty.PropertyId);
            System.out.println("PROPERTY ADDRESS: " + foundProperty.PropertyAddress);
            System.out.println("PROPERTY RENTAL AMOUNT: R" + foundProperty.PropertyRentalAmount);
            System.out.println("PROPERTY AGENT: " + foundProperty.AgentName);
            System.out.println("......");
        } else {
            System.out.println("......");
            System.out.println("Rental property with property Id: " + searchId + " was not found!");
            System.out.println("......");
        }
    }
    
    /**
     * Modifies existing property attributes
     * Supports partial updates while maintaining data integrity
     */
    public boolean UpdateProperty(String propertyId, String newAddress, Double newRentalAmount, String newAgentName) {
        PropertyModel propertyToUpdate = findPropertyById(propertyId);
        if (propertyToUpdate == null) return false;
        
        if (newAddress != null && !newAddress.trim().isEmpty()) {
            propertyToUpdate.PropertyAddress = newAddress;
        }
        
        if (newRentalAmount != null && validateRentalAmount(newRentalAmount)) {
            propertyToUpdate.PropertyRentalAmount = newRentalAmount;
        }
        
        if (newAgentName != null && !newAgentName.trim().isEmpty()) {
            propertyToUpdate.AgentName = newAgentName;
        }
        
        return true;
    }
    
    /**
     * Manages property updates through user interface
     * Guides user through attribute modification process
     */
    public void UpdateProperty() {
        System.out.print("\nEnter the property id to update: ");
        String updateId = scanner.nextLine();
        PropertyModel propertyToUpdate = findPropertyById(updateId);
        
        if (propertyToUpdate == null) {
            System.out.println("Error: Property not found!");
            return;
        }
        
        System.out.print("Enter the property address: ");
        String newAddress = scanner.nextLine();
        
        System.out.print("Enter the property rental amount: ");
        String rentalInput = scanner.nextLine();
        Double newRentalAmount = null;
        try {
            newRentalAmount = Double.parseDouble(rentalInput);
            if (!validateRentalAmount(newRentalAmount)) {
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid rental amount!");
            return;
        }
        
        System.out.print("Enter the property agent: ");
        String newAgent = scanner.nextLine();
        
        if (UpdateProperty(updateId, newAddress, newRentalAmount, newAgent)) {
            System.out.println("Property updated successfully!");
        }
    }
    
    /**
     * Removes property from management system
     * Ensures complete data removal from storage
     */
    public boolean DeleteProperty(String propertyId) {
        PropertyModel propertyToDelete = findPropertyById(propertyId);
        return propertyToDelete != null && properties.remove(propertyToDelete);
    }
    
    /**
     * Handles property deletion through user interface
     * Implements confirmation workflow for data protection
     */
    public void DeleteProperty() {
        System.out.print("\nEnter the property id to delete: ");
        String deleteId = scanner.nextLine();
        PropertyModel propertyToDelete = findPropertyById(deleteId);
        
        if (propertyToDelete == null) {
            System.out.println("Error: Property not found!");
            return;
        }
        
        System.out.print("Are you sure you want to delete property " + deleteId + " from the system? Yes (y) to delete: ");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("y") && DeleteProperty(deleteId)) {
            System.out.println("Property with Property Id: " + deleteId + " was deleted!");
        } else {
            System.out.println("Deletion cancelled.");
        }
    }
    
    /**
     * Validates rental amount input with business rules
     * Ensures compliance with minimum rental requirements
     */
    public double PropertyAmountValidation() {
        while (true) {
            try {
                System.out.print("Enter the property rental price per month: R ");
                String rentalInput = scanner.nextLine();
                double rentalAmount = Double.parseDouble(rentalInput);
                
                if (validateRentalAmount(rentalAmount)) {
                    return rentalAmount;
                } else {
                    System.out.println("You have entered an invalid amount!!!");
                    System.out.print("Please re-enter the property rental amount >> ");
                }
            } catch (NumberFormatException e) {
                System.out.println("You have entered an invalid amount!!!");
                System.out.print("Please re-enter the property rental amount >> ");
            }
        }
    }
    
    /**
     * Enforces minimum rental amount business rule
     * Validates financial data integrity
     */
    private boolean validateRentalAmount(double rentalAmount) {
        if (rentalAmount < 1500) {
            return false;
        }
        return true;
    }
    
    /**
     * Provides public access to rental amount validation
     * Enables external validation checks
     */
    public boolean PropertyAmountValidation(double rentalAmount) {
        return validateRentalAmount(rentalAmount);
    }
    
    /**
     * Generates comprehensive property portfolio report
     * Presents all managed properties in standardized format
     */
    public void PropertyRentalReport() {
        System.out.println("\n=== PROPERTY RENTAL REPORT - 2025 ===");
        if (properties.isEmpty()) {
            System.out.println("No properties available for rent.");
            return;
        }
        
        for (int i = 0; i < properties.size(); i++) {
            PropertyModel property = properties.get(i);
            System.out.println("Property " + (i + 1));
            System.out.println("PROPERTY ID: " + property.PropertyId);
            System.out.println("PROPERTY ADDRESS: " + property.PropertyAddress);
            System.out.println("PROPERTY RENTAL AMOUNT: R" + property.PropertyRentalAmount);
            System.out.println("PROPERTY AGENT: " + property.AgentName);
            System.out.println();
        }
    }
    
    /**
     * Manages application termination process
     * Ensures clean resource release and system shutdown
     */
    public void ExitPropertyApplication() {
        System.out.println("\nThank you for using Property Rental Management System!");
        System.out.println("Application exited successfully.");
        if (scanner != null) {
            scanner.close();
        }
    }
    
    /**
     * Internal property location mechanism
     * Implements efficient property retrieval by identifier
     */
    private PropertyModel findPropertyById(String propertyId) {
        for (PropertyModel property : properties) {
            if (property.PropertyId.equals(propertyId)) {
                return property;
            }
        }
        return null;
    }
    
    /**
     * Provides access to system input handler
     * Enables coordinated input management
     */
    public Scanner getScanner() {
        return scanner;
    }
}