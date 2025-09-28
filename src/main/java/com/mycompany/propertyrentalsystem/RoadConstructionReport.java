/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Road Construction Report Class - Specialized Implementation
 * ----------------------------------------------------------
 * Extends base road construction functionality with reporting capabilities
 * Generates formatted construction progress reports
 * Provides user-friendly output of construction achievements
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */

public class RoadConstructionReport extends RoadsConstructed {
    
    /**
     * Initializes road construction report with complete data
     * Prepares instance for report generation operations
     */
    public RoadConstructionReport(String city, int totalRoadsConstructed) {
        super(city, totalRoadsConstructed);
    }
    
    /**
     * Generates comprehensive construction progress report
     * Formats and displays city data with construction achievements
     * Presents information in standardized report structure
     */
    public void printRoadsConstructedReport() {
        System.out.println("\nROAD CONSTRUCTION REPORT");
        System.out.println("*********************************************************************");
        System.out.println("CITY: " + getCity());
        System.out.println("ROADS CONSTRUCTED: " + getTotalRoadsConstructed());
        System.out.println("*********************************************************************");
    }
}