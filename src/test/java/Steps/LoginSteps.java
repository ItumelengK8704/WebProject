
package Steps;

import Pages.LoginPage;
import Pages.DashBoardPage;
import Utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginSteps extends Base {

    private LoginPage loginPage;
    private DashBoardPage dashBoardPage;

    @Given("I enter the admin username")
    public void i_enter_the_admin_username() {

        loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(
                ConfigReader.get("adminUsername"));
    }

    @Given("I enter the admin password")
    public void i_enter_the_admin_password() {

        loginPage.enterPassword(
                ConfigReader.get("adminPassword"));
    }

    @When("I click on the submit button")
    public void i_click_on_the_submit_button() {

        loginPage.verifyLoginCredentials(
                ConfigReader.get("adminUsername"),
                ConfigReader.get("adminPassword"));

        loginPage.clickSubmitButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {

        dashBoardPage = new DashBoardPage(getDriver());

        dashBoardPage.verifyLoginSuccess();
    }
}
