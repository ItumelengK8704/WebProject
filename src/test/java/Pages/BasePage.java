
package Pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import org.openqa.selenium.Keys;

public class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {

        this.driver = driver;
    }

    public void verifyAlertContains(String expectedText) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver, Duration.ofSeconds(10));

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();

        if (!alertText.contains(expectedText)) {

            throw new AssertionError(
                    "Expected alert text: " + expectedText
                            + " but found: " + alertText);
        }

        alert.accept();
    }
    protected String acceptAlert() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        Alert alert = wait.until(
                ExpectedConditions.alertIsPresent());

        String alertMessage = alert.getText();

        alert.accept();

        return alertMessage;
    }

    protected void click(WebElement element) {

        WebDriverWait wait =
                new WebDriverWait(
                        driver, Duration.ofSeconds(10));

        wait.until(
                ExpectedConditions.elementToBeClickable(element)
        ).click();
    }


    protected void enterText(WebElement element, String text) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(element));

        element.click();

        Keys selectAllKey = System.getProperty("os.name")
                .toLowerCase().contains("mac")
                ? Keys.COMMAND : Keys.CONTROL;

        element.sendKeys(Keys.chord(selectAllKey, "a"));
        element.sendKeys(Keys.BACK_SPACE);

        wait.until(d -> "".equals(element.getDomProperty("value")));

        element.sendKeys(text);

        wait.until(d -> text.equals(element.getDomProperty("value")));
    }


    protected void selectByVisibleText(
            WebElement element, String value) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.elementToBeClickable(element));

        wait.until(d -> new Select(element)
                .getOptions()
                .stream()
                .anyMatch(option ->
                        option.getText().trim().equals(value)
                                && option.isEnabled()));

        Select select = new Select(element);

        select.selectByVisibleText(value);
    }

    protected void selectByValue(WebElement element, String value) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(element));

        Select select = new Select(element);

        select.selectByValue(value);
    }

}
