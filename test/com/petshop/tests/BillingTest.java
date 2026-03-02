package com.petshop.tests;

import com.petshop.pages.BillingPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver; // Dùng Chrome cho Brave
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BillingTest {
    WebDriver driver;
    BillingPage billingPage;

    @BeforeMethod
    public void setup() {
        // 1. Lấy đường dẫn thư mục dự án
        String projectPath = System.getProperty("user.dir");

        // 2. Chỉ định file chromedriver.exe (phải trùng tên file bạn vừa paste vào)
        System.setProperty("webdriver.chrome.driver", projectPath + "\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();

        // 3. Đường dẫn tới Brave (Kiểm tra xem máy bạn có đúng đường dẫn này không)
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        options.addArguments("--start-maximized");

        driver = new ChromeDriver(options);
        driver.get("http://localhost:8080/petshop/billing");
        billingPage = new BillingPage(driver);
    }

    @Test
    public void testCalculateBilling() {
        billingPage.addProduct("Dog Food", "2");
        String total = billingPage.getTotalPrice();
        Assert.assertEquals(total, "200", "Tổng tiền hiển thị sai!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}