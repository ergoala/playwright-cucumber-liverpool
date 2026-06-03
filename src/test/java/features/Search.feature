Feature: Product search on the Liverpool home page

  Scenario Outline: User searches for a product from the home page
    Given the user opens the Liverpool MX home page
    When the user searches for the term "<term>"
    Then the URL contains "<urlFragment>"
    And search results are shown

    Examples:
      | term   | urlFragment |
      | iPhone | iPhone      |
      | laptop | laptop      |
