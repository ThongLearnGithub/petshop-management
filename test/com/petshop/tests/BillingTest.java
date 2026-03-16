package com.petshop.tests;

import com.petshop.Base.BaseTest;
import com.petshop.pages.BillingPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BillingTest extends BaseTest {

    @Test
    public void testThanhToanThanhCong() {
        // 1. Mở trang web thật có form nhập liệu
        driver.get("https://formy-project.herokuapp.com/form");

        BillingPage billingPage = new BillingPage(driver);

        // 2. Điền thông tin
        billingPage.enterPetName("Husky");
        billingPage.enterQunatity("2");
        billingPage.clickBilling();

        // 3. Kiểm tra thông báo trả về
        String thongBao = billingPage.layThongBaoThanhCong();
        Assert.assertTrue(thongBao.contains("The form was successfully submitted!"), "Error: Billing announce wrong!");
    }
}