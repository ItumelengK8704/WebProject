package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id = "register-first-name")
    WebElement firstNameField;

    @FindBy(id = "register-last-name")
    WebElement lastNameField;

    @FindBy(id = "register-email")
    WebElement emailField;

    @FindBy(id = "register-password")
    WebElement passwordField;

    @FindBy(id = "register-submit")
    WebElement submitButton;

    public void enterFirstName(String firstName) {
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void clickSubmit() {
        submitButton.click();
    }
}
