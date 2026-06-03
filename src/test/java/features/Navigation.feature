Feature: Category navigation from the home page

  Scenario: User opens the hamburger menu
    Given the user opens the Liverpool MX home page
    When the user opens the hamburger menu
    Then the Liverpool logo is still visible
