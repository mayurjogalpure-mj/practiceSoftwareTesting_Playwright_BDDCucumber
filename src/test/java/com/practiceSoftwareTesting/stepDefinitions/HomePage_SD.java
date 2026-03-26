package com.practiceSoftwareTesting.stepDefinitions;

import com.practiceSoftwareTesting.pageObjects.HomePage;
import fixtures.ProductNamesAndPrices;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.assertj.core.api.Assertions;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class HomePage_SD extends HomePage {

    public String userNavigationPage;

    @Given("user is logged in")
    public void userIsLoggedIn() {

    }

    @When("user navigates to the {string}")
    public void userNavigatesTo(String pageName) {
        userNavigationPage = navigateTo(pageName);
    }

    @Then("user should get the correct page title")
    public void userShouldGetTheCorrectPageTitle() {
        Assertions.assertThat(page.title()).isEqualTo(getCorrectPageTitle(userNavigationPage));
    }

    @When("user searches for {string} product")
    public void userSearchesForProduct(String productName) {
        searchProduct(productName);
    }

    @Then("user should see the partial and the exact matching products for {string}")
    public void userShouldSeeThePartialAndTheExactMatchingProducts(String productName) {
        List<String> productNames = getSearchedProductNames();

        for (String product : productNames) {
            Assertions.assertThat(product).contains(productName);
        }
    }

    @And("user should see the following matching products")
    public void userShouldSeeTheFollowingMatchingProducts(List<String> products) {

        Assertions.assertThat(getSearchedProductNames()).containsAll(products);
    }

    @DataTableType
    public ProductNamesAndPrices getProductNamesAndPrices(Map<String, String> row) {

        return new ProductNamesAndPrices(row.get("Product(s)"), row.get("Prices"));
    }

    @Then("user should see the respective product prices")
    public void userShouldSeeTheRespectiveProductPrices(List<ProductNamesAndPrices> expectedProductNamesAndPrices) {
        List<ProductNamesAndPrices> actualProductNamesAndPrices = validateProductPrices();

        Assertions.assertThat(actualProductNamesAndPrices).containsExactlyInAnyOrderElementsOf(expectedProductNamesAndPrices);
    }

    @When("user sorts by {string}")
    public void userSortsProductBy(String sortBy) {
        sortProductsBy(sortBy);
    }

    @Then("user sees the {string}")
    public void userSeesFirstProduct(String firstProduct) {

        Assertions.assertThat(getFirstProduct()).isEqualTo(firstProduct);
    }
}
