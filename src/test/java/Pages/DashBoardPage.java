
package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashBoardPage extends BasePage {

    public DashBoardPage(WebDriver driver) {

        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(xpath = "//button[span[text()='Menu']]")
    private WebElement menuButton;
    @FindBy(xpath = "//span[text()='Admin Panel']")
    private WebElement adminPanel;


    // Page methods

    public void verifyLoginSuccess() {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        wait.until(
                ExpectedConditions.visibilityOf(adminPanel));
    }

    public void clickMenu() {
        click(menuButton);
    }

    public void clickAdminPanel() {
        click(adminPanel);
    }
}
