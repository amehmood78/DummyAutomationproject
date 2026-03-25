package com.auc.edu.testcases;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import com.auc.edu.pages.LandingPage;



public class LandingTest extends BaseTest {
// BaseTest gives us: driver, wait, setUp(), tearDown() for free

    // This test class will contain all the test methods related to the Landing Page
    @Test
    
    // Each test method will use the setup from BaseTest and interact with the LandingPage
    @DisplayName("Test the Landing Page form submission")
    
    // This test will fill out the form on the landing page and submit it
    public void testLandingPage() {
        // 1. Create an instance of the LandingPage
        LandingPage landingPage = new LandingPage(driver, wait);

        // 2. Use the methods from LandingPage to interact with the page
        landingPage.enterFullName("John Doe");
        landingPage.enterEmail("john.doe@example.com");
        landingPage.enterCurrentAddress("123 Main St");
        landingPage.enterPermanentAddress("456 Oak Ave");
        landingPage.clickSubmit();
    }
   
    // Additional test methods can be added here to cover more scenarios related to the Landing Page
    @Test
   
    // This test will fill out the form with invalid data and submit it
    @DisplayName("Test the Landing Page form submission with invalid data")
    
    // This test will fill out the form with empty fields and submit it
    public void testLandingPageWithInvalidData() {
        // 1. Create an instance of the LandingPage
        LandingPage landingPage = new LandingPage(driver, wait);

        // 2. Use the methods from LandingPage to interact with the page
        landingPage.enterFullName("John Doe");
        landingPage.enterEmail("invalid-email");
        landingPage.enterCurrentAddress("123 Main St");
        landingPage.enterPermanentAddress("456 Oak Ave");
        landingPage.clickSubmit();
    }
    // Additional test methods can be added here to cover more scenarios related to the Landing Page
    @Test
    // This test will fill out the form with empty fields and submit it
    @DisplayName("Test the Landing Page form submission with empty fields")
   
   // This test will fill out the form with empty fields and submit it
    public void testLandingPageWithEmptyFields() {
        // 1. Create an instance of the LandingPage
        LandingPage landingPage = new LandingPage(driver, wait);

        // 2. Use the methods from LandingPage to interact with the page
        landingPage.enterFullName("");
        landingPage.enterEmail("");
        landingPage.enterCurrentAddress("");
        landingPage.enterPermanentAddress("");
        landingPage.clickSubmit();
    }
    // Additional test methods can be added here to cover more scenarios related to the Landing Page
    @Test
    // This test will fill out the form with special characters and submit it
    @DisplayName("Test the Landing Page form submission with special characters")   
    public void testLandingPageWithSpecialCharacters() {
        // 1. Create an instance of the LandingPage
        LandingPage landingPage = new LandingPage(driver, wait);

        // 2. Use the methods from LandingPage to interact with the page
        landingPage.enterFullName("John @ Doe!");
        landingPage.enterEmail("john.doe@example.com");
        landingPage.enterCurrentAddress("123 Main St");
        landingPage.enterPermanentAddress("456 Oak Ave");
        landingPage.clickSubmit();
    }
    // Additional test methods can be added here to cover more scenarios related to the Landing Page
    @Test
    // This test will fill out the form with long input and submit it
    @DisplayName("Test the Landing Page form submission with long input")
   // This test will fill out the form with long input and submit it
    public void testLandingPageWithLongInput() {
        // 1. Create an instance of the LandingPage
        LandingPage landingPage = new LandingPage(driver, wait);

        // 2. Use the methods from LandingPage to interact with the page
        String longName = "John Doe".repeat(50); // Repeat to create a long name
        landingPage.enterFullName(longName);
        landingPage.enterEmail("john.doe@example.com");
        landingPage.enterCurrentAddress("123 Main St");
        landingPage.enterPermanentAddress("456 Oak Ave");
        landingPage.clickSubmit();  
    }
}


