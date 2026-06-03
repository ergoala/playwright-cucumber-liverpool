package stepsdefinitions;

import io.cucumber.java.en.Given;
import pages.HomePage;

public class CommonSteps {

    public static HomePage homePage;

    @Given("the user opens the Liverpool MX home page")
    public void the_user_opens_the_liverpool_mx_home_page() {
        homePage = new HomePage().acceptCookiesIfPresent();
    }
}
