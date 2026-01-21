@carprices
Feature: Searching New Cars
  In order to search new cars
  As a User
  I have to navigate to carwale.com

  Scenario Outline: Fetching Car Names and Prices
    Given user navigates to carwale website
    When user mouseover to new cars
    Then user clicks on Findnewcars link
    And user clicks on "<carBrand>" car
    And user validates carTitle as "<carTitle>"
    And user find the car name and prices
    Examples:
      | carBrand | carTitle    |
      | Toyota   | Toyota Cars |
      | Kia      | Kia Cars    |
      | Honda    | Honda Cars  |
      | BMW      | BMW Cars    |