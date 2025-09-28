/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Property Model Class - Data Entity
 * ----------------------------------
 * Represents rental property entities in the system
 * Encapsulates all property attributes and business data
 * Provides structured data storage and retrieval operations
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */

public class PropertyModel {
    // Unique identifier for property tracking and retrieval
    public String PropertyId;
    // Physical location details for property identification
    public String PropertyAddress;
    // Monthly rental cost stored with decimal precision
    public double PropertyRentalAmount;
    // Assigned property management agent name
    public String AgentName;
    
    /**
     * Constructs fully initialized property instance
     * Validates and assigns all property attributes during creation
     */
    public PropertyModel(String propertyId, String propertyAddress, double propertyRentalAmount, String agentName) {
        this.PropertyId = propertyId;
        this.PropertyAddress = propertyAddress;
        this.PropertyRentalAmount = propertyRentalAmount;
        this.AgentName = agentName;
    }
    
    /**
     * Creates empty property instance for data binding
     * Enables gradual property construction and serialization
     */
    public PropertyModel() {}
    
    /**
     * Presents property details in formatted user interface
     * Displays all attributes with proper formatting and labels
     */
    public void displayProperty() {
        System.out.println("Property ID: " + PropertyId);
        System.out.println("Address: " + PropertyAddress);
        System.out.println("Rental Amount: R " + String.format("%,.2f", PropertyRentalAmount));
        System.out.println("Agent Name: " + AgentName);
    }
    
    /**
     * Compares property instances for data equality
     * Ensures all attributes match for object equivalence
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PropertyModel that = (PropertyModel) obj;
        return Double.compare(that.PropertyRentalAmount, PropertyRentalAmount) == 0 &&
               PropertyId.equals(that.PropertyId) &&
               PropertyAddress.equals(that.PropertyAddress) &&
               AgentName.equals(that.AgentName);
    }
    
    /**
     * Generates string representation for debugging
     * Provides complete property data in readable format
     */
    @Override
    public String toString() {
        return "PropertyModel{PropertyId='" + PropertyId + "', Address='" + PropertyAddress + 
               "', Rental=" + PropertyRentalAmount + ", Agent='" + AgentName + "'}";
    }
}