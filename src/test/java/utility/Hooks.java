package utility;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    public static BrowserDriver driver;

    @Before
    public void setUp() {
        driver = new BrowserDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && BrowserDriver.page != null) {
            try {
                byte[] screenshot = BrowserDriver.page.screenshot(
                        new com.microsoft.playwright.Page.ScreenshotOptions()
                                .setTimeout(5000)
                                .setAnimations(com.microsoft.playwright.options.ScreenshotAnimations.DISABLED));
                scenario.attach(screenshot, "image/png", scenario.getName());
            } catch (RuntimeException e) {
                System.err.println("Could not take screenshot: " + e.getMessage());
            }
        }
        if (driver != null) driver.close();
    }
}
