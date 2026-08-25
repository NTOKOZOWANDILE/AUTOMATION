package com.automation;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SauceDemoTest {

    @Test
    public void sauceDemoTest() {

        WebDriver driver = new EdgeDriver();

        try {

            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            // ==========================================
            // STEP 1: OPEN WEBSITE
            // ==========================================

            System.out.println("STEP 1: Opening SauceDemo...");

            driver.get("https://www.saucedemo.com/");

            System.out.println("Page opened.");
            System.out.println("Page title: " + driver.getTitle());


            // ==========================================
            // STEP 2: LOGIN
            // ==========================================

            System.out.println();
            System.out.println("STEP 2: Logging in...");

            WebElement username =
                    driver.findElement(By.id("user-name"));

            WebElement password =
                    driver.findElement(By.id("password"));

            WebElement loginButton =
                    driver.findElement(By.id("login-button"));

            username.sendKeys("standard_user");
            System.out.println("Username entered.");

            password.sendKeys("secret_sauce");
            System.out.println("Password entered.");

            loginButton.click();
            System.out.println("Login button clicked.");


            // ==========================================
            // STEP 3: VERIFY LOGIN
            // ==========================================

            System.out.println();
            System.out.println("STEP 3: Verifying successful login...");

            WebElement productsTitle =
                    driver.findElement(By.className("title"));

            String pageTitle = productsTitle.getText();

            System.out.println("Page heading: " + pageTitle);

            assertEquals("Products", pageTitle);

            System.out.println("Login verification: PASS");


            // ==========================================
            // STEP 4: ADD 3 PRODUCTS
            // ==========================================

            System.out.println();
            System.out.println("STEP 4: Adding 3 products...");

            WebElement product1 =
                    driver.findElement(
                            By.id("add-to-cart-sauce-labs-backpack")
                    );

            WebElement product2 =
                    driver.findElement(
                            By.id("add-to-cart-sauce-labs-bike-light")
                    );

            WebElement product3 =
                    driver.findElement(
                            By.id("add-to-cart-sauce-labs-bolt-t-shirt")
                    );

            product1.click();
            System.out.println("Product 1 added: Sauce Labs Backpack");

            product2.click();
            System.out.println("Product 2 added: Sauce Labs Bike Light");

            product3.click();
            System.out.println("Product 3 added: Sauce Labs Bolt T-Shirt");


            // ==========================================
            // STEP 5: VERIFY 3 PRODUCTS IN CART
            // ==========================================

            System.out.println();
            System.out.println("STEP 5: Verifying 3 products in cart...");

            WebElement cartBadge =
                    driver.findElement(By.className("shopping_cart_badge"));

            String cartCount = cartBadge.getText();

            System.out.println("Products currently in cart: " + cartCount);

            assertEquals("3", cartCount);

            System.out.println("3-product verification: PASS");


            // ==========================================
            // STEP 6: REMOVE 1 PRODUCT
            // ==========================================

            System.out.println();
            System.out.println("STEP 6: Removing 1 product...");

            WebElement removeProduct =
                    driver.findElement(
                            By.id("remove-sauce-labs-bike-light")
                    );

            removeProduct.click();

            System.out.println(
                    "Removed product: Sauce Labs Bike Light"
            );


            // ==========================================
            // STEP 7: VERIFY 2 PRODUCTS REMAIN
            // ==========================================

            System.out.println();
            System.out.println("STEP 7: Verifying 2 products remain...");

            WebElement updatedCartBadge =
                    driver.findElement(
                            By.className("shopping_cart_badge")
                    );

            String updatedCartCount = updatedCartBadge.getText();

            System.out.println(
                    "Products currently in cart: "
                            + updatedCartCount
            );

            assertEquals("2", updatedCartCount);

            System.out.println("2-product verification: PASS");


            // ==========================================
            // STEP 8: OPEN CART
            // ==========================================

            System.out.println();
            System.out.println("STEP 8: Opening shopping cart...");

            driver.findElement(
                    By.className("shopping_cart_link")
            ).click();

            System.out.println("Shopping cart opened.");


            // ==========================================
            // STEP 9: VERIFY CART
            // ==========================================

            System.out.println();
            System.out.println("STEP 9: Checking cart contents...");

            List<WebElement> cartItems =
                    driver.findElements(
                            By.className("cart_item")
                    );

            System.out.println(
                    "Number of products in cart: "
                            + cartItems.size()
            );

            assertEquals(2, cartItems.size());

            System.out.println("Cart verification: PASS");


            // ==========================================
            // STEP 10: CHECKOUT
            // ==========================================

            System.out.println();
            System.out.println("STEP 10: Starting checkout...");

            driver.findElement(By.id("checkout")).click();

            System.out.println("Checkout button clicked.");


            // ==========================================
            // STEP 11: ENTER CUSTOMER INFORMATION
            // ==========================================

            System.out.println();
            System.out.println("STEP 11: Entering customer information...");

            driver.findElement(By.id("first-name"))
                    .sendKeys("Ntokozo");

            System.out.println("First name entered.");

            driver.findElement(By.id("last-name"))
                    .sendKeys("Mthembu");

            System.out.println("Last name entered.");

            driver.findElement(By.id("postal-code"))
                    .sendKeys("4001");

            System.out.println("Postal code entered.");


            // ==========================================
            // STEP 12: CONTINUE
            // ==========================================

            System.out.println();
            System.out.println("STEP 12: Continuing to order overview...");

            driver.findElement(By.id("continue")).click();

            System.out.println("Continue button clicked.");


            // ==========================================
            // STEP 13: VERIFY ORDER OVERVIEW
            // ==========================================

            System.out.println();
            System.out.println("STEP 13: Verifying order overview...");

            WebElement overviewTitle =
                    driver.findElement(By.className("title"));

            System.out.println(
                    "Page heading: "
                            + overviewTitle.getText()
            );

            assertEquals(
                    "Checkout: Overview",
                    overviewTitle.getText()
            );

            System.out.println("Order overview verification: PASS");


            // ==========================================
            // STEP 14: FINISH ORDER
            // ==========================================

            System.out.println();
            System.out.println("STEP 14: Completing the order...");

            driver.findElement(By.id("finish")).click();

            System.out.println("Finish button clicked.");


            // ==========================================
            // STEP 15: VERIFY ORDER COMPLETION
            // ==========================================

            System.out.println();
            System.out.println("STEP 15: Verifying order completion...");

            WebElement confirmation =
                    driver.findElement(
                            By.className("complete-header")
                    );

            String confirmationMessage =
                    confirmation.getText();

            System.out.println(
                    "Confirmation message: "
                            + confirmationMessage
            );

            assertEquals(
                    "Thank you for your order!",
                    confirmationMessage
            );

            System.out.println("Order completion verification: PASS");


            // ==========================================
            // FINAL RESULT
            // ==========================================

            System.out.println();
            System.out.println("=================================");
            System.out.println("PASS");
            System.out.println("SauceDemo order completed successfully.");
            System.out.println("3 products were added.");
            System.out.println("1 product was removed.");
            System.out.println("2 products remained in the cart.");
            System.out.println("Checkout completed.");
            System.out.println("Order confirmation verified.");
            System.out.println("=================================");

        } finally {

            System.out.println();
            System.out.println("Closing browser...");

            driver.quit();

            System.out.println("Browser closed.");
        }
    }
}