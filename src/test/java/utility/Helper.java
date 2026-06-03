package utility;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Helper {

    private final Page page;
    private final JsonLocatorStore locatorStore;

    public Helper(Page page, String locatorResourcePath) {
        this.page = page;
        this.locatorStore = new JsonLocatorStore(locatorResourcePath);
    }

    public Locator locator(String pageBlock, String key) {
        String selector = locatorStore.get(pageBlock, key);
        return page.locator(selector);
    }

    public void clickOnWebElement(String pageBlock, String key) {
        locator(pageBlock, key).first().click();
    }

    public void fillWebElement(String pageBlock, String key, String text) {
        Locator el = locator(pageBlock, key).first();
        el.click();
        el.fill(text);
    }

    public void pressKey(String pageBlock, String key, String keyboardKey) {
        locator(pageBlock, key).first().press(keyboardKey);
    }

    public String getText(String pageBlock, String key) {
        return locator(pageBlock, key).first().innerText();
    }

    public int countElements(String pageBlock, String key) {
        return locator(pageBlock, key).count();
    }

    public void expectVisible(String pageBlock, String key) {
        PlaywrightAssertions.assertThat(locator(pageBlock, key).first()).isVisible();
    }

    public void expectUrlContains(String fragment) {
        PlaywrightAssertions.assertThat(page).hasURL(java.util.regex.Pattern.compile(".*" + java.util.regex.Pattern.quote(fragment) + ".*"));
    }
}
