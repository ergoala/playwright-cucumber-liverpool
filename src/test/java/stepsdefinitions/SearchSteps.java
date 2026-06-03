package stepsdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class SearchSteps {

    @When("the user searches for the term {string}")
    public void the_user_searches_for_the_term(String term) {
        CommonSteps.homePage.searchProduct(term);
    }

    @Then("the URL contains {string}")
    public void the_url_contains(String fragment) {
        CommonSteps.homePage.validateUrlContains(fragment);
    }

    @And("search results are shown")
    public void search_results_are_shown() {
        int total = CommonSteps.homePage.resultsCount();
        Assert.assertTrue("Expected at least one result, got " + total, total > 0);
    }
}
