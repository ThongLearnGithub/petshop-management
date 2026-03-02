package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillingPage {
    WebDriver driver;

    // 1. Khai báo các thành phần trên giao diện (Locators)
    // Bạn cần thay đổi ID cho đúng với giao diện Web của bạn
    By txtProductName = By.id("pname");
    By txtQuantity = By.id("pqty");
    By btnAdd = By.id("addbtn");
    By lblTotal = By.id("totalAmount");

    public BillingPage(WebDriver driver) {
        this.driver = driver;
    }

    // 2. Các hành động trên trang
    public void addProduct(String name, String qty) {
        driver.findElement(txtProductName).sendKeys(name);
        driver.findElement(txtQuantity).sendKeys(qty);
        driver.findElement(btnAdd).click();
    }

    public String getTotalPrice() {
        return driver.findElement(lblTotal).getText();
    }
}