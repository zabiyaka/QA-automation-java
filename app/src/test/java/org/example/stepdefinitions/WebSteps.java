package org.example.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;

public class WebSteps {
    private WebDriver driver;
    private WebDriverWait wait;

    @Before
    public void setUp() {
        //System.setProperty("webdriver.chrome.driver", "/путь/к/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    @Description("I open browser and navigate to \"https://www.selenium.dev\"") //Allure
    @DisplayName("I open browser and navigate to \"https://www.selenium.dev\"") //JUnit5
    @Given("I open browser and navigate to {string}")
    public void i_open_browser_and_navigate_to(String url) {
        driver.get(url);
    }

    @Then("I should see page title {string}")
    public void i_should_see_page_title(String expectedTitle) {
        assertTrue(driver.getTitle().contains(expectedTitle),
            () -> "Actual title: " + driver.getTitle());
        // УБРАЛИ driver.quit() - теперь закрытие в @After
    }

    @When("I click on search icon")
    public void i_click_on_search_icon() {
        WebElement searchButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector(".DocSearch-Button, [data-testid='search-button'], .search-button")
            )
        );
        searchButton.click();
    }

    @When("I enter search term {string}")
    public void i_enter_search_term(String term) {
        WebElement searchInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("#docsearch-input, [data-testid='search-input'], .search-input")
            )
        );
        searchInput.sendKeys(term);
        
        // Заменим Thread.sleep на ожидание
        try {
            Thread.sleep(1000); // временное решение
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("I should see search results containing {string}")
    public void i_should_see_search_results_containing(String expectedText) {
        WebElement firstResult = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector(".DocSearch-Hit-title, .search-result, [data-testid*='result']")
            )
        );
        assertTrue(firstResult.getText().contains(expectedText),
            () -> "Actual text: " + firstResult.getText());
        // УБРАЛИ driver.quit() - теперь закрытие в @After
    }
}