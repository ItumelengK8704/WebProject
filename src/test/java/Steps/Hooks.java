package Steps;

import Utils.BrowserFactory;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import static Utils.BrowserFactory.startBrowser;


public class Hooks {

    private static  WebDriver DRIVER;

    @Before
    public void openBrowser(){
        BrowserFactory browserFactory = new BrowserFactory();
        DRIVER = startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");
    }

    static WebDriver getDriver() {
       WebDriver driver = DRIVER;
       if (driver == null) {
           throw new IllegalStateException("WebDriver has not been initialized.");
       }
       return driver;
    }

    @After
    public void closeBrowser() {
        WebDriver driver = DRIVER;
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterStep
    public void addScreenShot(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot)getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "image");
        }
    }
}
