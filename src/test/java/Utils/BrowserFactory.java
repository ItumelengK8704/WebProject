package Utils;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserFactory {

    public static WebDriver startBrowser(
            String browserChoice, String url) {

        WebDriver driver;

        boolean isGitHubActions = "true".equalsIgnoreCase(
                System.getenv("GITHUB_ACTIONS"));

        ChromeOptions chromeOptions = new ChromeOptions();

        if (isGitHubActions) {

            chromeOptions.addArguments("--headless=new");
            chromeOptions.addArguments("--no-sandbox");
            chromeOptions.addArguments("--disable-dev-shm-usage");
            chromeOptions.addArguments("--window-size=1920,1080");
        }

        switch (browserChoice.toLowerCase()) {

            case "chrome":
                driver = new ChromeDriver(chromeOptions);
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

            if (isGitHubActions) {
                driver.manage().window().setSize(
                        new Dimension(1920, 1080));
            } else {
                driver.manage().window().maximize();
            }

            driver.get(url);

            System.out.println("Browser window size: "
                    + driver.manage().window().getSize());

            return driver;

        } catch (RuntimeException e) {

            driver.quit();
            throw e;
        }
    }
}