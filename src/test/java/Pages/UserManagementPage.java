
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class UserManagementPage extends BasePage {

    public UserManagementPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locators

    @FindBy(xpath = "//button[text()='Users']")
    private WebElement usersTab;

    @FindBy(xpath = "//input[contains(@placeholder,'Search users')]")
    private WebElement searchField;

    // Actions

    public void clickUsersTab() {
        click(usersTab);
    }

    public void searchUserByEmail(String email) {
        enterText(searchField, email);
    }

    private By getUserStatusButton(String email,
                                   String status) {

        return By.xpath(
                "//tr[.//td[normalize-space()='" + email + "']]"
                        + "//button[normalize-space()='" + status + "']");
    }

    public void activateUser(String email) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        WebElement inactiveButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        getUserStatusButton(email, "Inactive")));

        click(inactiveButton);
    }

    public void confirmUserActivation() {
        acceptAlert();
    }

    public boolean isUserActivated(String email) {

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        return wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                getUserStatusButton(email, "Active")))
                .isDisplayed();
    }
}
