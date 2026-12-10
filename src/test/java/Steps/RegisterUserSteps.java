
package Steps;

import Pages.RegisterPage;
import TestData.GenerateTestData;
import Utils.ConfigReader;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;

public class RegisterUserSteps extends Base {

    private WebDriver driver;

    private RegisterPage registerPage;

    private final GenerateTestData testData =
            new GenerateTestData();

    private String firstName;
    private String lastName;
    private String email;

    private static String registeredEmail;
    private static String registeredPassword;

    @Given("I am on the home page")
    public void i_am_on_the_home_page() {

        driver = getDriver();

        registerPage = new RegisterPage(driver);

        driver.get(ConfigReader.get("baseUrl"));
    }

    @Given("I click on the login button")
    public void i_click_on_the_login_button() {

        registerPage.clickLoginButton();
    }

    @Given("i click on sign up here link")
    public void i_click_on_sign_up_here_link() {

        registerPage.clickSignUpLink();
    }

    @Given("i enter a the first name")
    public void i_enter_a_the_first_name() {

        firstName = testData.generateFirstName();

        registerPage.enterFirstName(firstName);
    }

    @Given("i enter the last name")
    public void i_enter_the_last_name() {

        lastName = testData.generateLastName();

        registerPage.enterLastName(lastName);
    }

    @Given("i enter a the email")
    public void i_enter_a_the_email() {


        email = testData.generateEmail(firstName, lastName);
        registeredEmail = email;
        registerPage.enterEmail(email);
    }

    @Given("i enter the password")
    public void i_enter_the_password() {

        registeredPassword = testData.generatePassword();

        registerPage.enterPassword(registeredPassword);
    }

    @Given("i enter the confirm password")
    public void i_enter_the_confirm_password() {

        registerPage.enterConfirmPassword(registeredPassword);
    }

    @Given("I select Do Not Use from the group dropdown")
    public void i_select_from_the_group_dropdown() {

        registerPage.selectGroup(
                ConfigReader.get("registrationGroup"));
    }

    @When("I click on the Create Account button")
    public void i_click_on_the_create_account_button() {

        registerPage.clickCreateAccountButton();
    }

    @Then("I should be registered successfully")
    public void i_should_be_registered_successfully() {

        registerPage.verifyRegistrationSuccess();

        System.out.println(
                "Registered user email: " + email);
    }

    @When("I click on the Login Here link")
    public void i_click_on_the_login_here_link() {

        registerPage.clickLoginHereLink();
    }
    public static String getRegisteredEmail() {
        return registeredEmail;
    }

    public static String getRegisteredPassword() {

        return registeredPassword;
    }
}
