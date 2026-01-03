Feature: Testing web navigation and search

  Scenario: User should see correct title on main page
    Given I open browser and navigate to "https://www.selenium.dev"
    Then I should see page title "Selenium"

  Scenario: User can search in documentation
    Given I open browser and navigate to "https://www.selenium.dev"
    When I click on search icon
    And I enter search term "Grid"
    Then I should see search results containing "Grid"