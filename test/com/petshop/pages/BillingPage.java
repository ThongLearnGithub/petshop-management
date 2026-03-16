package com.petshop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BillingPage {
    private WebDriver driver;

    // Thay đổi Locators trỏ vào trang web thật
    private By txtPetName = By.id("first-name");
    private By txtQuantity = By.id("last-name");
    private By btnBilling = By.cssSelector(".btn-primary");
    private By msgSuccess = By.cssSelector(".alert-success");

    public BillingPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterPetName(String ten) {
        driver.findElement(txtPetName).sendKeys(ten);
    }

    public void enterQunatity(String sl) {
        driver.findElement(txtQuantity).sendKeys(sl);
    }

    public void clickBilling() {
        driver.findElement(btnBilling).click();
    }

    public String layThongBaoThanhCong() {
        // Thêm lệnh chờ tối đa 5 giây để đợi cái bảng thông báo hiện ra sau khi bấm nút
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(msgSuccess));
        return driver.findElement(msgSuccess).getText();
    }
}