package stepsdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class NavigationSteps {

    @When("the user opens the hamburger menu")
    public void the_user_opens_the_hamburger_menu() {
        CommonSteps.homePage.openHamburgerMenu();
    }

    @Then("the Liverpool logo is still visible")
    public void the_liverpool_logo_is_still_visible() {
        CommonSteps.homePage.validateLogoVisible();
    }
}
