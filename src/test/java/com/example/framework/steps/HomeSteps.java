package com.example.framework.steps;

import com.example.framework.hooks.Hooks;
import com.example.framework.utils.JsonDataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.Map;

public class HomeSteps {

    WebDriver driver;

    @Given("I launch Google homepage")
    public void launchHome() {
        driver = Hooks.getDriver();
        driver.get("https://www.google.com");
        Assert.assertTrue(driver.getTitle().contains("Google"));
    }

    @Then("I print firstname and lastname for customer {string}")
    public void printCustomer(String custId) {
        Map<String, String> data = JsonDataReader.getCustomerById(custId);
        System.out.println("Firstname: " + data.get("Firstname") + ", Lastname: " + data.get("lastname"));
    }
}