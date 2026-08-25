package com.automation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UploadTest {

    @Test
    public void fileUploadTest() {

        System.out.println("STEP 1: Opening upload page...");

        WebDriver driver = new EdgeDriver();

        try {

            driver.get("https://the-internet.herokuapp.com/upload");

            System.out.println("Page opened.");
            System.out.println("Page title: " + driver.getTitle());

            System.out.println();
            System.out.println("STEP 2: Locating the file upload field...");

            WebElement uploadField = driver.findElement(By.id("file-upload"));

            System.out.println("File upload field found.");

            System.out.println();
            System.out.println("STEP 3: Locating student.txt...");

            String filePath = new File("student.txt").getAbsolutePath();

            System.out.println("File path: " + filePath);

            System.out.println();
            System.out.println("STEP 4: Uploading student.txt...");

            uploadField.sendKeys(filePath);

            System.out.println("student.txt selected for upload.");

            System.out.println();
            System.out.println("STEP 5: Clicking Upload...");

            WebElement uploadButton = driver.findElement(By.id("file-submit"));

            uploadButton.click();

            System.out.println("Upload button clicked.");

            System.out.println();
            System.out.println("STEP 6: Verifying uploaded file...");

            WebElement uploadedFile = driver.findElement(By.id("uploaded-files"));

            String uploadedFileName = uploadedFile.getText();

            System.out.println("Uploaded file shown on page: "
                    + uploadedFileName);

            System.out.println();
            System.out.println("STEP 7: Checking result...");

            assertEquals("student.txt", uploadedFileName);

            System.out.println("=================================");
            System.out.println("PASS");
            System.out.println("student.txt was uploaded successfully.");
            System.out.println("=================================");

        } finally {

            System.out.println();
            System.out.println("Closing browser...");

            driver.quit();

            System.out.println("Browser closed.");
        }
    }
}