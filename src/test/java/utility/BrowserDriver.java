package utility;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitUntilState;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class BrowserDriver {

    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;
    public static Page page;

    public static Properties config;

    public BrowserDriver() {
        config = loadConfig();

        boolean headless = Boolean.parseBoolean(config.getProperty("headless", "false"));
        double slowMo = Double.parseDouble(config.getProperty("slowMo", "0"));
        double timeout = Double.parseDouble(config.getProperty("timeout", "30000"));
        String baseUrl = config.getProperty("baseUrl");

        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(headless)
                        .setSlowMo(slowMo)
        );

        context = browser.newContext(
                new Browser.NewContextOptions()
                        .setLocale("es-MX")
                        .setViewportSize(1366, 768)
        );

        page = context.newPage();
        page.setDefaultTimeout(timeout);

        double navigationTimeout = Double.parseDouble(config.getProperty("navigationTimeout", "60000"));
        page.navigate(baseUrl,
                new Page.NavigateOptions()
                        .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                        .setTimeout(navigationTimeout));
    }

    public void close() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }

    private Properties loadConfig() {
        Properties props = new Properties();
        try (InputStream in = getClass().getClassLoader()
                .getResourceAsStream("config/configurations.properties")) {
            if (in == null) {
                throw new IllegalStateException("config/configurations.properties not found on the classpath");
            }
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException("Error reading configurations.properties", e);
        }
        return props;
    }
}
