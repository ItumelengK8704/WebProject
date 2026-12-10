

package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {

        public LoginPage(WebDriver driver) {

            super(driver);

            PageFactory.initElements(driver, this);
        }

        // Locators

        @FindBy(id = "login-email")
        private WebElement username;

        @FindBy(id = "login-password")
        private WebElement password;

        @FindBy(id = "login-submit")
        private WebElement submitButton;


        // Page methods

        public void enterUsername(String email) {

            enterText(username, email);
        }

        public void enterPassword(String userPassword) {

            enterText(password, userPassword);
        }

        public void clickSubmitButton() {

            click(submitButton);
        }

        public void verifyLoginCredentials(String expectedEmail,
                                           String expectedPassword) {

            String actualEmail = username.getDomProperty("value");
            String actualPassword = password.getDomProperty("value");

            if (!expectedEmail.equals(actualEmail)) {
                throw new AssertionError(
                        "Login email does not match the Admin email");
            }

            if (!expectedPassword.equals(actualPassword)) {
                throw new AssertionError(
                        "Login password does not match the Admin password");
            }

            System.out.println("Admin email verified successfully");
            System.out.println("Admin password verified successfully");
        }

        public void verifyLogoutSuccess() {

            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(15));

            wait.until(ExpectedConditions.visibilityOf(username));
        }
    }


