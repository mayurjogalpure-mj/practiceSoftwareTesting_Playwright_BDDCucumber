package com.practiceSoftwareTesting.base;

import com.microsoft.playwright.Locator;
import io.cucumber.java.Before;
import io.qameta.allure.Step;

public class BaseTest extends BasePage {

//    @Before
//    public void before() {
//        String url = "https://www.practicesoftwaretesting.com";
//        page.navigate(url);
//        System.out.println("Navigated to: " + url);
//        validateSmoothLaunch();
//    }

    @Step("Validate smooth launch")
    public void validateSmoothLaunch() {
        Locator productImage = page.locator(".card-img-top");
        page.waitForResponse(response -> response.url().contains("/products?page")
                        && response.status() == 200,
                () -> productImage.first().isVisible());
    }
}
