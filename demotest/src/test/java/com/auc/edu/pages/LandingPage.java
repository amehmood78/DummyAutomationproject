package com.auc.edu.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebElement;

public class LandingPage {

    // Initialize WebDriver
   // WebDriverManager.chromedriver().setup();
    // Note: WebDriverManager automatically handles driver binaries, so no need to set system property manually
    private WebDriver driver;
    // Initialize WebDriverWait
   private WebDriverWait wait;

// Define WebElements using @FindBy annotation
@FindBy (id="userName")
private WebElement userName;
@FindBy (id="userEmail")
private WebElement userEmail;
@FindBy (id="currentAddress")
private WebElement currentAddress;
@FindBy (id="permanentAddress")
private WebElement permanentAddress;
@FindBy (id="submit")
private WebElement submit;


// Constructor to initialize WebDriver and WebElements
public LandingPage(WebDriver driver, WebDriverWait wait) {
    // Assign the driver to the class variable
    this.driver=driver;
    this.wait=wait;
    // Initialize WebElements using PageFactory
    PageFactory.initElements(driver, this);

}
// Methods to interact with the WebElements
public void enterFullName(String fullName) {
   // Send the full name to the userName input field
    // Wait until the userName element is visible before proceeding
    wait.until(ExpectedConditions.visibilityOf(userName));
    // Send the full name to the userName input field again (this line seems redundant and can be removed)
    userName.sendKeys(fullName);
}
// Methods to interact with the WebElements
public void enterEmail(String email) {
    // Wait until the userEmail element is visible before proceeding
    wait.until(ExpectedConditions.visibilityOf(userEmail));
    userEmail.sendKeys(email);
}
// Methods to interact with the WebElements
public void enterCurrentAddress(String address) {
   // Wait until the currentAddress element is visible before proceeding
    wait.until(ExpectedConditions.visibilityOf(currentAddress));
    currentAddress.sendKeys(address);
}
// Methods to interact with the WebElements
public void enterPermanentAddress(String address) {
    // Wait until the permanentAddress element is visible before proceeding
    wait.until(ExpectedConditions.visibilityOf(permanentAddress));
    // Send the permanent address to the permanentAddress input field
    permanentAddress.sendKeys(address);
}
// Methods to interact with the WebElements
public void clickSubmit() {
    // Wait until the submit button is clickable before proceeding
    wait.until(ExpectedConditions.elementToBeClickable(submit));
    submit.click();
}


}
