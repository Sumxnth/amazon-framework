Feature: Search and Add Product

  Scenario: Search for a product on Amazon
    Given User is on Amazon homepage
    When User searches for "Laptop"
    Then Product results should be displayed
