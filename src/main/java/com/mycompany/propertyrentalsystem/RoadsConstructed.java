/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Roads Constructed Abstract Class - Base Implementation
 * -----------------------------------------------------
 * Provides foundational structure for road construction data
 * Implements core data storage and retrieval functionality
 * Serves as base class for specialized road construction reports
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */

public abstract class RoadsConstructed implements iRoadsConstructed {
    // Geographical location identifier
    private String city;
    // Quantitative measure of construction progress
    private int totalRoadsConstructed;
    
    /**
     * Constructs road construction data instance
     * Initializes with complete geographical and quantitative data
     */
    public RoadsConstructed(String city, int totalRoadsConstructed) {
        this.city = city;
        this.totalRoadsConstructed = totalRoadsConstructed;
    }
    
    /**
     * Provides access to construction location data
     * @return city name where construction occurred
     */
    @Override
    public String getCity() {
        return city;
    }
    
    /**
     * Retrieves construction achievement metrics
     * @return total number of roads successfully built
     */
    @Override
    public int getTotalRoadsConstructed() {
        return totalRoadsConstructed;
    }
}