package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()='Login']")
    WebElement loginButton;

    @FindBy(id = "signup-toggle")
    WebElement signUpLink;

    @FindBy(id = "register-firstName")
    WebElement firstNameField;

    @FindBy(id = "register-lastName")
    WebElement lastNameField;

    @FindBy(id = "register-email")
    WebElement emailField;

    @FindBy(id = "register-password")
    WebElement passwordField;

    @FindBy(id = "register-confirmPassword")
    WebElement confirmPasswordField;

    @FindBy(xpath = "//select[@id='register-group']")
    WebElement groupDropdown;

    @FindBy(id = "register-submit")
    WebElement createAccountButton;

    @FindBy(xpath = "//button[@id='login-toggle']")
    private WebElement loginHereLink;



    public void clickLoginButton() {
        click(loginButton);
    }

    public void clickSignUpLink() {
        click(signUpLink);
    }

    public void enterFirstName(String firstName) {
        enterText(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        enterText(lastNameField, lastName);
    }

    public void enterEmail(String email) {
        enterText(emailField, email);
    }

    public void enterPassword(String password) {
        enterText(passwordField, password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        enterText(confirmPasswordField, confirmPassword);
    }


    public void selectGroup(String groupName) {

        selectByVisibleText(groupDropdown, groupName);
    }


    public void clickCreateAccountButton() {
        click(createAccountButton);
    }

    public void verifyRegistrationSuccess() {
        verifyAlertContains("successfully");
    }

    public String acceptRegistrationAlert() {

        return acceptAlert();
    }

    public void clickLoginHereLink() {

        click(loginHereLink);
    }
    public void verifyLogoutSuccess() {

        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOf(loginButton));
    }
}