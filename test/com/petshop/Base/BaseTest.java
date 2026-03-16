package com.petshop.Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class BaseTest {
    // Dùng từ khóa 'protected' để các class con (như LoginTest) có thể lấy biến driver này ra dùng
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // 1. Cấu hình dùng trình duyệt Brave
        ChromeOptions options = new ChromeOptions();
        // Nhớ kiểm tra lại xem đường dẫn brave.exe
        options.setBinary("C:\\Program Files\\BraveSoftware\\Brave-Browser\\Application\\brave.exe");

        // 2. Khởi tạo WebDriver
        driver = new ChromeDriver(options);

        // 3. Phóng to cửa sổ để test không bị khuất nút bấm
        driver.manage().window().maximize();

        // 4. Thiết lập Implicit Wait (Đợi ngầm tối đa 10 giây cho mọi thao tác tìm phần tử)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void tearDown() {
        // 5. Dọn dẹp: Tắt trình duyệt sau khi test xong để không bị nặng máy
        if (driver != null) {
            driver.quit();
        }
    }
}