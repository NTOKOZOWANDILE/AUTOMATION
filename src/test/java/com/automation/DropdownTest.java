package com.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {

    @Test
    public void dropdownTest() throws InterruptedException {

        WebDriver driver = new EdgeDriver();

        try {

            // --------------------------------------------------
            // STEP 1: Open the dropdown page
            // --------------------------------------------------

            System.out.println("STEP 1: Opening dropdown page...");

            driver.get("https://the-internet.herokuapp.com/dropdown");

            Thread.sleep(2000);

            System.out.println("Page opened.");
            System.out.println("Page title: " + driver.getTitle());

            // --------------------------------------------------
            // STEP 2: Find the dropdown
            // --------------------------------------------------

            System.out.println("\nSTEP 2: Finding the dropdown...");

            Select dropdown = new Select(
                    driver.findElement(By.id("dropdown"))
            );

            System.out.println("Dropdown found.");

            Thread.sleep(1500);

            // --------------------------------------------------
            // STEP 3: Select Option 1 using visible text
            // --------------------------------------------------

            System.out.println("\nSTEP 3: Selecting Option 1 using visible text...");

            dropdown.selectByVisibleText("Option 1");

            Thread.sleep(2000);

            String selectedOption = dropdown
                    .getFirstSelectedOption()
                    .getText();

            System.out.println("Selected option: " + selectedOption);

            // --------------------------------------------------
            // STEP 4: Verify Option 1
            // --------------------------------------------------

            System.out.println("\nSTEP 4: Verifying Option 1...");

            assertEquals("Option 1", selectedOption);

            System.out.println("Option 1 verification: PASS");

            Thread.sleep(1500);

            // --------------------------------------------------
            // STEP 5: Select Option 2 using its value
            // --------------------------------------------------

            System.out.println("\nSTEP 5: Selecting Option 2 using its value...");

            dropdown.selectByValue("2");

            Thread.sleep(2000);

            selectedOption = dropdown
                    .getFirstSelectedOption()
                    .getText();

            System.out.println("Selected option: " + selectedOption);

            // --------------------------------------------------
            // STEP 6: Verify Option 2
            // --------------------------------------------------

            System.out.println("\nSTEP 6: Verifying Option 2...");

            assertEquals("Option 2", selectedOption);

            System.out.println("Option 2 verification: PASS");

            Thread.sleep(1500);

            // --------------------------------------------------
            // STEP 7: Select an option using its index
            // --------------------------------------------------

            System.out.println("\nSTEP 7: Selecting an option using its index...");

            // Index 0 = Please select an option
            // Index 1 = Option 1
            // Index 2 = Option 2

            dropdown.selectByIndex(1);

            Thread.sleep(2000);

            selectedOption = dropdown
                    .getFirstSelectedOption()
                    .getText();

            System.out.println("Selected option using index 1: "
                    + selectedOption);

            // --------------------------------------------------
            // STEP 8: Print selected value
            // --------------------------------------------------

            System.out.println("\nSTEP 8: Printing selected value...");

            String selectedValue = dropdown
                    .getFirstSelectedOption()
                    .getAttribute("value");

            System.out.println("Selected visible text: " + selectedOption);
            System.out.println("Selected value: " + selectedValue);

            Thread.sleep(1500);

            // --------------------------------------------------
            // FINAL RESULT
            // --------------------------------------------------

            System.out.println("\n=================================");
            System.out.println("PASS");
            System.out.println("Dropdown exercise completed.");
            System.out.println("=================================");

        } finally {

            Thread.sleep(2000);

            System.out.println("\nClosing browser...");

            driver.quit();

            System.out.println("Browser closed.");
        }
    }
}