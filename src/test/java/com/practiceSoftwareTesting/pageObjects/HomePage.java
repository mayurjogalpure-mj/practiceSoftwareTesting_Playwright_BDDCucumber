package com.practiceSoftwareTesting.pageObjects;

import com.microsoft.playwright.Locator;
import com.practiceSoftwareTesting.base.BasePage;
import fixtures.ProductNamesAndPrices;
import io.qameta.allure.Step;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends BasePage {

    String homePageTitle = "Practice Software Testing - Toolshop - v5.0";
    String contectPageTitle = "Contact Us - Practice Software Testing - Toolshop - v5.0";

    Locator searchQuery = page.locator("#search-query");
    Locator searchButton = page.locator("//button[normalize-space(text())='Search']");
    Locator productImage = page.locator(".card-img-top");
    Locator getSearchedProductNames = page.locator(".card-title");
    Locator getSearchedProductPrices = page.locator("//span[@data-test='product-price']");
    Locator sortProductsByDD = page.locator(".form-select");


    public HomePage() {
        String homePageTitle = page.title();
        System.out.println("Home Page Title: " + homePageTitle);
    }

    @Step("Navigate to")
    public String navigateTo(String pageName) {
        switch (pageName) {
            case "Home Page":
                page.navigate("https://www.practicesoftwaretesting.com/");
                System.out.println("Navigated to: " + pageName);
                break;
            case "Contact Page":
                page.navigate("https://www.practicesoftwaretesting.com/contact");
                System.out.println("Navigated to: " + pageName);
                break;
        }

        return pageName;
    }

    @Step("Get correct page title")
    public String getCorrectPageTitle(String userNavigationPage) {
        return switch (userNavigationPage) {
            case "Home Page" -> homePageTitle;
            case "Contact Page" -> contectPageTitle;
            default -> "";
        };
    }

    @Step("Search product")
    public void searchProduct(String productName) {
        fillText(searchQuery, productName);
        searchButton.click();
        page.waitForResponse(response -> response.url().contains("/products/search?q")
                        && response.status() == 200,
                () -> productImage.first().isVisible());
    }

    @Step("Get searched product names")
    public List<String> getSearchedProductNames() {
        List<String> searchedProductsNames = getSearchedProductNames.allInnerTexts();
        printMessage("Searched product names: " + searchedProductsNames);

        return searchedProductsNames;
    }

    @Step("Get searched product prices")
    public List<String> getSearchedProductPrices() {
        List<String> searchedProductsPrices = getSearchedProductPrices.allInnerTexts();
        printMessage("Searched product prices: " + searchedProductsPrices);

        return searchedProductsPrices;
    }

    @Step("Validate product prices")
    public List<ProductNamesAndPrices> validateProductPrices() {

        List<String> names = getSearchedProductNames();
        List<String> prices = getSearchedProductPrices();

        // Takes the smaller size between the lists
        int size = Math.min(names.size(), prices.size());

        List<ProductNamesAndPrices> list = new ArrayList<>();

        for (int i = 0; i < size; i++) {
            list.add(new ProductNamesAndPrices(
                    names.get(i).trim(),
                    prices.get(i).trim()
            ));
        }

        return list;
    }

    @Step("Sort Products")
    public void sortProductsBy(String sortBy) {
        sortProductsByDD.selectOption(sortBy);

        page.waitForResponse(response -> response.url().contains("products?page")
                        && response.status() == 200,
                () -> getSearchedProductNames.first().isVisible());

        printMessage("Products are sorted by: " + sortBy);
    }

    @Step("Check first product")
    public String getFirstProduct() {
        String firstProduct = getSearchedProductNames.first().textContent().trim();

        printMessage("First Product is: " + firstProduct);

        return firstProduct;
    }
}
