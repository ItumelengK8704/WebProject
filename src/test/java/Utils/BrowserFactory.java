
package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {

    public static WebDriver startBrowser(
            String browserChoice, String url) {

        WebDriver driver;

        ChromeOptions options = new ChromeOptions();


        if ("true".equalsIgnoreCase(System.getenv("GITHUB_ACTIONS"))) {

            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        driver = new ChromeDriver(options);


        switch (browserChoice.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver(options);
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browserChoice);
        }

        try {

            driver.manage().window().maximize();

            driver.get(url);

            return driver;

        } catch (RuntimeException e) {

            driver.quit();

            throw e;
        }
    }


}
