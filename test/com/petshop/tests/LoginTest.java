package com.petshop.tests;

import com.petshop.Base.BaseTest;
import com.petshop.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginThanhCong() {
        // 1. Mở trang web Herokuapp
        driver.get("https://the-internet.herokuapp.com/login");

        LoginPage loginPage = new LoginPage(driver);

        // 2. Nhập tài khoản thật của trang web này để test
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        loginPage.clickLogIn();

        // 3. Kiểm tra kết quả (Validation)
        // Đăng nhập thành công thì URL trang này sẽ có đuôi là "/secure"
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/secure"), "Error: Navigation failed after Log In");
    }
}