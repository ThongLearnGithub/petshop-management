package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    // 1. Khai báo Locators (Sửa luôn ở trên này)
    private By txtUsername = By.id("username");
    private By txtPassword = By.id("password");
    // Đổi cssSelector lên đây
    private By btnLogin = By.cssSelector("button[type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        driver.findElement(txtUsername).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(txtPassword).sendKeys(pass);
    }

    public void clickLogIn() {
        // Chỉ gọi hành động click thôi
        driver.findElement(btnLogin).click();
    }
}