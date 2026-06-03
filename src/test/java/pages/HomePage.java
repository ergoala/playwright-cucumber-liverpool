package pages;

import utility.BrowserDriver;
import utility.Helper;

public class HomePage {

    private static final String BLOCK = "HomePage";
    private final Helper he;

    public HomePage() {
        this.he = new Helper(BrowserDriver.page, "locatorsDefinition/HomePage.json");
    }

    public HomePage acceptCookiesIfPresent() {
        try {
            he.locator(BLOCK, "CookieAcceptButton")
              .first()
              .click(new com.microsoft.playwright.Locator.ClickOptions().setTimeout(3000));
        } catch (RuntimeException ignored) {
            // Banner doesn't always show up; if it's not there, just continue.
        }
        return this;
    }

    public HomePage searchProduct(String term) {
        com.microsoft.playwright.Locator input = he.locator(BLOCK, "SearchInput").first();
        input.click();
        input.pressSequentially(term, new com.microsoft.playwright.Locator.PressSequentiallyOptions().setDelay(40));
        input.press("Enter");
        BrowserDriver.page.waitForURL("**/tienda?s=*",
                new com.microsoft.playwright.Page.WaitForURLOptions().setTimeout(30000));
        return this;
    }

    public HomePage openHamburgerMenu() {
        he.clickOnWebElement(BLOCK, "HamburgerMenu");
        return this;
    }

    public HomePage openCategory(String category) {
        String selectorTemplate = "role=link[name=/^" + java.util.regex.Pattern.quote(category) + "$/i]";
        BrowserDriver.page.locator(selectorTemplate).first().click();
        return this;
    }

    public int resultsCount() {
        com.microsoft.playwright.Locator results = he.locator(BLOCK, "SearchResultsGrid");
        results.first().waitFor(new com.microsoft.playwright.Locator.WaitForOptions().setTimeout(30000));
        return results.count();
    }

    public HomePage validateLogoVisible() {
        he.expectVisible(BLOCK, "Logo");
        return this;
    }

    public HomePage validateUrlContains(String fragment) {
        he.expectUrlContains(fragment);
        return this;
    }
}
