package com.automation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import java.io.File;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DownloadTest {

    @Test
    public void downloadTest() throws InterruptedException {

        System.out.println("STEP 1: Configuring download folder...");

        // Project download folder
        String downloadPath = System.getProperty("user.dir") + "\\downloads";

        System.out.println("Download folder: " + downloadPath);

        // Configure Edge to automatically download files
        EdgeOptions options = new EdgeOptions();

        options.addArguments("--disable-popup-blocking");

        options.setExperimentalOption("prefs", java.util.Map.of(
                "download.default_directory", downloadPath,
                "download.prompt_for_download", false,
                "download.directory_upgrade", true
        ));

        WebDriver driver = new EdgeDriver(options);

        try {

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("Browser started.");

            // STEP 2
            System.out.println();
            System.out.println("STEP 2: Opening download page...");

            driver.get("https://the-internet.herokuapp.com/download");

            System.out.println("Page opened.");
            System.out.println("Page title: " + driver.getTitle());

            // STEP 3
            System.out.println();
            System.out.println("STEP 3: Finding a file to download...");

            WebElement fileLink = driver.findElement(
                    By.cssSelector("#content a")
            );

            String expectedFileName = fileLink.getText();

            System.out.println("File selected: " + expectedFileName);

            // STEP 4
            System.out.println();
            System.out.println("STEP 4: Clicking the file...");

            fileLink.click();

            System.out.println("Download started.");

            // STEP 5
            System.out.println();
            System.out.println("STEP 5: Waiting for download to complete...");

            File downloadFolder = new File(downloadPath);

            File downloadedFile = new File(
                    downloadFolder,
                    expectedFileName
            );

            int attempts = 0;

            while (!downloadedFile.exists() && attempts < 30) {

                Thread.sleep(1000);

                attempts++;

                System.out.println(
                        "Waiting for download... " + attempts + " second(s)"
                );
            }

            // STEP 6
            System.out.println();
            System.out.println("STEP 6: Checking whether file exists...");

            boolean fileExists = downloadedFile.exists();

            System.out.println("File exists: " + fileExists);

            // STEP 7
            System.out.println();
            System.out.println("STEP 7: Checking file size...");

            long fileSize = 0;

            if (fileExists) {
                fileSize = downloadedFile.length();
            }

            System.out.println("File size: " + fileSize + " bytes");

            boolean fileHasContent = fileSize > 0;

            System.out.println(
                    "File size greater than zero: " + fileHasContent
            );

            // STEP 8
            System.out.println();
            System.out.println("STEP 8: Printing filename...");

            System.out.println("Downloaded filename: " + expectedFileName);

            // STEP 9
            System.out.println();
            System.out.println("STEP 9: Final result...");
            System.out.println("=================================");

            if (fileExists && fileHasContent) {

                System.out.println("PASS");
                System.out.println("File downloaded successfully.");
                System.out.println("Filename: " + expectedFileName);
                System.out.println("Size: " + fileSize + " bytes");

            } else {

                System.out.println("FAIL");

                if (!fileExists) {
                    System.out.println("File does not exist.");
                }

                if (!fileHasContent) {
                    System.out.println("File size is zero.");
                }
            }

            System.out.println("=================================");

            // JUnit verification
            assertTrue(
                    fileExists && fileHasContent,
                    "Downloaded file must exist and have a size greater than zero."
            );

        } finally {

            System.out.println();
            System.out.println("Closing browser...");

            driver.quit();

            System.out.println("Browser closed.");
        }
    }
}