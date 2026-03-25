package com.auc.edu.utils;

/**
 * Model class representing one row of test data from testdata.json.
 * Each field maps directly to a JSON key.
 */
public class TestData {

    private String testCase;
    private String fullName;
    private String email;
    private String currentAddress;
    private String permanentAddress;

    // Default constructor required by Jackson for deserialization
    public TestData() {}

    // Getters
    public String getTestCase()          { return testCase; }
    public String getFullName()          { return fullName; }
    public String getEmail()             { return email; }
    public String getCurrentAddress()    { return currentAddress; }
    public String getPermanentAddress()  { return permanentAddress; }

    // Setters required by Jackson
    public void setTestCase(String testCase)                   { this.testCase = testCase; }
    public void setFullName(String fullName)                   { this.fullName = fullName; }
    public void setEmail(String email)                         { this.email = email; }
    public void setCurrentAddress(String currentAddress)       { this.currentAddress = currentAddress; }
    public void setPermanentAddress(String permanentAddress)   { this.permanentAddress = permanentAddress; }

    // Useful for logging
    @Override
    public String toString() {
        return String.format("TestData{testCase='%s', fullName='%s', email='%s'}",
                testCase, fullName, email);
    }
}