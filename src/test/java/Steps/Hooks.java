
package Steps;

import Utils.BrowserFactory;
import Utils.ConfigReader;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

public class Hooks {

    private static WebDriver driver;

    @Before
    public void setUp() {

        driver = BrowserFactory.startBrowser(
                ConfigReader.get("browser"),
                ConfigReader.get("baseUrl")
        );

        System.out.println(
                "WebDriver initialized successfully");
    }

    public static WebDriver getDriver() {

        if (driver == null) {

            throw new IllegalStateException(
                    "WebDriver has not been initialized.");
        }

        return driver;
    }

    @After
    public void tearDown(Scenario scenario) {

        if (driver != null) {

            try {

                if (scenario.isFailed()) {

                    byte[] screenshot =
                            ((TakesScreenshot) driver)
                                    .getScreenshotAs(
                                            OutputType.BYTES);

                    scenario.attach(
                            screenshot,
                            "image/png",
                            "Failed Scenario"
                    );
                }

            } finally {

                try {

                    driver.quit();

                } finally {

                    driver = null;
                }
            }
        }
    }
}
