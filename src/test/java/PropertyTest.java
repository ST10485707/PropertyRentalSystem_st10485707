/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

/**
 * Property Test Class - Comprehensive Unit Testing
 * -----------------------------------------------
 * Validates system functionality through automated testing
 * Ensures business logic compliance and data integrity
 * Implements test-driven development methodologies
 * 
 * @author Mila Mpengesi
 * Student Number ST10485707
 */
package com.mycompany.propertyrentalsystem;

import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class PropertyTest {
    
    private Property propertyManager;
    private PropertyModel testProperty1;
    private PropertyModel testProperty2;
    
    /**
     * Prepares test environment before each execution
     * Establishes consistent test data foundation
     */
    @BeforeEach
    void setUp() {
        testProperty1 = new PropertyModel("PROP001", "123 Main Street, Cape Town", 2000.0, "John Smith");
        testProperty2 = new PropertyModel("PROP002", "456 Oak Avenue, Johannesburg", 3000.0, "Sarah Johnson");
        
        ArrayList<PropertyModel> initialProperties = new ArrayList<>();
        initialProperties.add(testProperty1);
        initialProperties.add(testProperty2);
        
        propertyManager = new Property(initialProperties);
    }
    
    /**
     * Verifies successful property retrieval functionality
     * Confirms accurate data return for valid identifiers
     */
    @Test
    @DisplayName("SearchProperty_ReturnProperty - Should return property when found")
    void SearchProperty_ReturnProperty() {
        String existingPropertyId = "PROP001";
        PropertyModel result = propertyManager.SearchProperty(existingPropertyId);
        
        assertNotNull(result, "Property should be found when searching with valid ID");
        assertEquals(existingPropertyId, result.PropertyId, "Property ID should match the search criteria");
    }
    
    /**
     * Validates proper handling of non-existent property searches
     * Ensures graceful failure for invalid identifiers
     */
    @Test
    @DisplayName("SearchProperty_NotFound - Should return null when property not found")
    void SearchProperty_NotFound() {
        String nonExistingPropertyId = "NONEXISTENT123";
        PropertyModel result = propertyManager.SearchProperty(nonExistingPropertyId);
        assertNull(result, "Should return null when property ID does not exist");
    }
    
    /**
     * Confirms successful property attribute modification
     * Verifies data persistence after update operations
     */
    @Test
    @DisplayName("UpdateProperty_ReturnSuccess - Should successfully update property details")
    void UpdateProperty_ReturnSuccess() {
        String propertyId = "PROP001";
        String newAddress = "789 Updated Street, Durban";
        Double newRentalAmount = 2500.0;
        String newAgentName = "Michael Brown";
        
        PropertyModel originalProperty = propertyManager.SearchProperty(propertyId);
        assertNotNull(originalProperty, "Property should exist before update");
        
        boolean result = propertyManager.UpdateProperty(propertyId, newAddress, newRentalAmount, newAgentName);
        assertTrue(result, "Property update should return true on success");
        
        PropertyModel updatedProperty = propertyManager.SearchProperty(propertyId);
        assertEquals(newAddress, updatedProperty.PropertyAddress, "Address should be updated");
    }
    
    /**
     * Tests complete property removal from system
     * Verifies data consistency post-deletion
     */
    @Test
    @DisplayName("DeleteProperty_ReturnSuccess - Should successfully delete property")
    void DeleteProperty_ReturnSuccess() {
        String propertyId = "PROP001";
        int initialSize = propertyManager.getProperties().size();
        
        PropertyModel propertyToDelete = propertyManager.SearchProperty(propertyId);
        assertNotNull(propertyToDelete, "Property should exist before deletion");
        
        boolean result = propertyManager.DeleteProperty(propertyId);
        assertTrue(result, "Property deletion should return true on success");
        
        PropertyModel deletedProperty = propertyManager.SearchProperty(propertyId);
        assertNull(deletedProperty, "Property should not exist after deletion");
    }
    
    /**
     * Validates rental amount acceptance criteria
     * Confirms business rule enforcement for valid amounts
     */
    @Test
    @DisplayName("PropertyAmountValidation_AmountIsValid - Should return true for valid rental amounts")
    void PropertyAmountValidation_AmountIsValid() {
        assertTrue(propertyManager.PropertyAmountValidation(1500.0), 
            "Minimum amount (R1500.00) should be valid");
        assertTrue(propertyManager.PropertyAmountValidation(2000.0), 
            "R2000.00 should be valid");
    }
    
    /**
     * Tests rental amount rejection for invalid values
     * Ensures business rule compliance for financial data
     */
    @Test
    @DisplayName("PropertyAmountValidation_AmountInValid - Should return false for invalid rental amounts")
    void PropertyAmountValidation_AmountInValid() {
        assertFalse(propertyManager.PropertyAmountValidation(1499.99), 
            "Amount just below minimum (R1499.99) should be invalid");
        assertFalse(propertyManager.PropertyAmountValidation(0.0), 
            "Zero amount should be invalid");
    }
}

