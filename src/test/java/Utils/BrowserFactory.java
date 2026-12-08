package Utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrowserFactory {
    static WebDriver driver;

    public static WebDriver startBrowser(String browserChoice, String url) {

        ChromeOptions chromeOptions = new ChromeOptions();
        //chromeOptions.addArguments("--headless");

        switch (browserChoice.toLowerCase()) {
            case "chrome":
                driver = new org.openqa.selenium.chrome.ChromeDriver(chromeOptions);
                break;
            case "firefox":
                driver = new org.openqa.selenium.firefox.FirefoxDriver();
                break;
            case "edge":
                driver = new org.openqa.selenium.edge.EdgeDriver();
                break;
        }
        driver.manage().window().maximize();
        driver.get(url);
        return driver;
    }

}
