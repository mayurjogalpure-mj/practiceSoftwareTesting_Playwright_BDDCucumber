Feature: Home Page validations

  Scenario: Validate the Home Page title
    Given user is logged in
    When user navigates to the "Home Page"
    Then user should get the correct page title
    When user navigates to the "Contact Page"
    Then user should get the correct page title

  Scenario: Validate Product(s) visibility
    Given user is logged in
    When user searches for "Pliers" product
    Then user should see the partial and the exact matching products for "Pliers"
    And user should see the following matching products
      | Combination Pliers |
      | Pliers             |
      | Long Nose Pliers   |
      | Slip Joint Pliers  |

  Scenario: Validate Product(s) prices
    Given user is logged in
    When user searches for "Pliers" product
    Then user should see the respective product prices
      | Product(s)         | Prices |
      | Combination Pliers | $14.15 |
      | Pliers             | $12.01 |
      | Long Nose Pliers   | $14.24 |
      | Slip Joint Pliers  | $9.17  |

  Scenario Outline: Sorting of Products
    Given user is logged in
    When user sorts by "<Sort by>"
    Then user sees the "<First product>"
    Examples:
      | Sort by            | First product       |
      | Name (A - Z)       | Adjustable Wrench   |
      | Name (Z - A)       | Wood Saw            |
      | Price (High - Low) | Drawer Tool Cabinet |
      | Price (Low - High) | Washers             |

