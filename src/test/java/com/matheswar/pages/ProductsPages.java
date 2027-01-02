package com.matheswar.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductsPages {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product page locators
    private By backpackAddButton =
        By.id("add-to-cart-sauce-labs-backpack");

    private By cartButton =
        By.className("shopping_cart_link");

    // Constructor
    public ProductsPages(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(15)
        );
    }

    // Add product to cart
    public void addBackpackToCart() {
        wait.until(
            ExpectedConditions.urlContains("inventory.html")
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(backpackAddButton)
        ).click();
    }

    // Open shopping cart
    public void openCart() {
        wait.until(
            ExpectedConditions.elementToBeClickable(cartButton)
        ).click();

        wait.until(
            ExpectedConditions.urlContains("cart.html")
        );
    }
}
