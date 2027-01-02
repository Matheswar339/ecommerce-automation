package com.matheswar.tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RemoveFromCartTest {

    @Test
    public void removeProductFromCartTest() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        try {

            // Step 1: Browser setup
            driver.manage().window()
                    .setSize(new Dimension(1280, 720));

            // Step 2: Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Step 3: Login
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("user-name")))
                    .sendKeys("standard_user");

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("password")))
                    .sendKeys("secret_sauce");

            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("login-button"))).click();

            // Step 4: Verify login
            Assert.assertTrue(
                    wait.until(ExpectedConditions.urlContains(
                            "inventory.html")),
                    "Login failed");

            // Step 5: Add backpack to cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-sauce-labs-backpack")))
                    .click();

            // Step 6: Open shopping cart
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.className("shopping_cart_link")))
                    .click();

            wait.until(ExpectedConditions.urlContains("cart.html"));

            // Step 7: Verify product is in cart
            Assert.assertTrue(
                    wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.id("item_4_title_link")))
                            .isDisplayed(),
                    "Product was not added to cart");

            // Step 8: Remove product
            wait.until(ExpectedConditions.refreshed(
                    ExpectedConditions.elementToBeClickable(
                            By.id("remove-sauce-labs-backpack"))))
                    .click();

            // Step 9: Verify product is removed
            Assert.assertTrue(
                    wait.until(ExpectedConditions.invisibilityOfElementLocated(
                            By.id("item_4_title_link"))),
                    "Product was not removed from cart");

            System.out.println(
                    "Remove from Cart test passed successfully!");

        } finally {

            driver.quit();
        }
    }
}
