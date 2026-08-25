package com.automation;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeTest {

    @Test
    public void checkboxTest() throws InterruptedException {

        // Open Edge
        WebDriver driver = new EdgeDriver();

        try {

            // STEP 1: Open the page
            System.out.println("STEP 1: Opening checkbox page...");
            driver.get("https://the-internet.herokuapp.com/checkboxes");

            Thread.sleep(3000);

            // STEP 2: Find both checkboxes
            System.out.println("STEP 2: Finding both checkboxes...");

            List<WebElement> checkboxes =
                    driver.findElements(By.cssSelector("input[type='checkbox']"));

            System.out.println("Number of checkboxes found: " + checkboxes.size());

            Thread.sleep(3000);

            // STEP 3: Determine which checkbox is selected
            System.out.println("STEP 3: Checking current status...");

            System.out.println(
                    "Checkbox 1 selected: "
                    + checkboxes.get(0).isSelected()
            );

            System.out.println(
                    "Checkbox 2 selected: "
                    + checkboxes.get(1).isSelected()
            );

            Thread.sleep(3000);

            // STEP 4: Tick the unchecked checkbox
            System.out.println("STEP 4: Ticking unchecked checkbox...");

            if (!checkboxes.get(0).isSelected()) {
                System.out.println("Checkbox 1 is unchecked -> clicking it");
                checkboxes.get(0).click();
                Thread.sleep(3000);
            }

            if (!checkboxes.get(1).isSelected()) {
                System.out.println("Checkbox 2 is unchecked -> clicking it");
                checkboxes.get(1).click();
                Thread.sleep(3000);
            }

            // STEP 5: Show current status
            System.out.println("Current status after ticking:");

            System.out.println(
                    "Checkbox 1 selected: "
                    + checkboxes.get(0).isSelected()
            );

            System.out.println(
                    "Checkbox 2 selected: "
                    + checkboxes.get(1).isSelected()
            );

            Thread.sleep(3000);

            // STEP 6: Untick checked checkboxes
            System.out.println("STEP 5: Unticking checked checkboxes...");

            if (checkboxes.get(0).isSelected()) {
                System.out.println("Checkbox 1 is checked -> clicking it");
                checkboxes.get(0).click();
                Thread.sleep(3000);
            }

            if (checkboxes.get(1).isSelected()) {
                System.out.println("Checkbox 2 is checked -> clicking it");
                checkboxes.get(1).click();
                Thread.sleep(3000);
            }

            // STEP 7: Verify both are unchecked
            System.out.println("STEP 6: Verifying final status...");

            boolean checkbox1Unchecked =
                    !checkboxes.get(0).isSelected();

            boolean checkbox2Unchecked =
                    !checkboxes.get(1).isSelected();

            System.out.println(
                    "Checkbox 1 unchecked: "
                    + checkbox1Unchecked
            );

            System.out.println(
                    "Checkbox 2 unchecked: "
                    + checkbox2Unchecked
            );

            Thread.sleep(3000);

            // STEP 8: PASS / FAIL
            System.out.println("STEP 7: Final result...");

            if (checkbox1Unchecked && checkbox2Unchecked) {

                System.out.println("================================");
                System.out.println("PASS");
                System.out.println("Both checkboxes are unchecked.");
                System.out.println("================================");

            } else {

                System.out.println("================================");
                System.out.println("FAIL");
                System.out.println("Both checkboxes are NOT unchecked.");
                System.out.println("================================");
            }

            Thread.sleep(3000);

        } finally {

            System.out.println("Closing browser...");
            driver.quit();
        }
    }
}