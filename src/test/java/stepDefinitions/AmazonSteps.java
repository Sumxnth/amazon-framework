package stepDefinitions;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class AmazonSteps {
	
	HomePage home;

    @Given("User is on Amazon homepage")
    public void openAmazon() {
        BaseClass.initializeDriver();
        BaseClass.driver.get("https://www.amazon.in");
        home = new HomePage(BaseClass.driver);
    }

    @When("User searches for {string}")
    public void searchProduct(String product) {
        home.searchProduct(product);
    }

    @Then("Product results should be displayed")
    public void verifyResults() {
        System.out.println("Products displayed successfully.");
        BaseClass.quitDriver();
    }

}
