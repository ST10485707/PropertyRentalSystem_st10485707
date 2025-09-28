/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.propertyrentalsystem;

/**
 * Roads Construction Interface - Contract Definition
 * -------------------------------------------------
 * Defines standard operations for road construction data management
 * Establishes method signatures for city and roads data retrieval
 * Ensures consistent implementation across road construction classes
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */

public interface iRoadsConstructed {
    /**
     * Retrieves city name associated with construction data
     * @return city name where roads were constructed
     */
    String getCity();
    
    /**
     * Obtains total count of constructed roads
     * @return number of roads built in specified city
     */
    int getTotalRoadsConstructed();
}
