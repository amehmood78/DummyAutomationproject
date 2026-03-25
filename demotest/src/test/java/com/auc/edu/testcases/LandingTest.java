package com.auc.edu.testcases;

import com.auc.edu.pages.LandingPage;
import com.auc.edu.utils.JsonDataReader;
import com.auc.edu.utils.LoggerUtil;
import com.auc.edu.utils.TestData;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

@ExtendWith(ScreenshotExtension.class)
public class LandingTest extends BaseTest {

    private static final Logger log = LoggerUtil.getLogger(LandingTest.class);

    // Load all test data once — shared across all test methods
    private static final List<TestData> testDataList =
            JsonDataReader.getTestData("src/test/resources/testdata.json");

    @Test
    @DisplayName("Test the Landing Page form submission")
    public void testLandingPage() {
        TestData data = testDataList.get(0);
        log.info("▶ Running test case: {}", data.getTestCase());

        LandingPage landingPage = new LandingPage(driver, wait);
        landingPage.enterFullName(data.getFullName());
        landingPage.enterEmail(data.getEmail());
        landingPage.enterCurrentAddress(data.getCurrentAddress());
        landingPage.enterPermanentAddress(data.getPermanentAddress());
        landingPage.clickSubmit();
    }

    @Test
    @DisplayName("Test the Landing Page form submission with invalid data")
    public void testLandingPageWithInvalidData() {
        TestData data = testDataList.get(1);
        log.info("▶ Running test case: {}", data.getTestCase());

        LandingPage landingPage = new LandingPage(driver, wait);
        landingPage.enterFullName(data.getFullName());
        landingPage.enterEmail(data.getEmail());
        landingPage.enterCurrentAddress(data.getCurrentAddress());
        landingPage.enterPermanentAddress(data.getPermanentAddress());
        landingPage.clickSubmit();
    }

    @Test
    @DisplayName("Test the Landing Page form submission with empty fields")
    public void testLandingPageWithEmptyFields() {
        TestData data = testDataList.get(2);
        log.info("▶ Running test case: {}", data.getTestCase());

        LandingPage landingPage = new LandingPage(driver, wait);
        landingPage.enterFullName(data.getFullName());
        landingPage.enterEmail(data.getEmail());
        landingPage.enterCurrentAddress(data.getCurrentAddress());
        landingPage.enterPermanentAddress(data.getPermanentAddress());
        landingPage.clickSubmit();
    }

    @Test
    @DisplayName("Test the Landing Page form submission with special characters")
    public void testLandingPageWithSpecialCharacters() {
        TestData data = testDataList.get(3);
        log.info("▶ Running test case: {}", data.getTestCase());

        LandingPage landingPage = new LandingPage(driver, wait);
        landingPage.enterFullName(data.getFullName());
        landingPage.enterEmail(data.getEmail());
        landingPage.enterCurrentAddress(data.getCurrentAddress());
        landingPage.enterPermanentAddress(data.getPermanentAddress());
        landingPage.clickSubmit();
    }

    @Test
    @DisplayName("Test the Landing Page form submission with long input")
    public void testLandingPageWithLongInput() {
        TestData data = testDataList.get(4);
        log.info("▶ Running test case: {}", data.getTestCase());

        LandingPage landingPage = new LandingPage(driver, wait);
        landingPage.enterFullName(data.getFullName());
        landingPage.enterEmail(data.getEmail());
        landingPage.enterCurrentAddress(data.getCurrentAddress());
        landingPage.enterPermanentAddress(data.getPermanentAddress());
        landingPage.clickSubmit();
    }
}