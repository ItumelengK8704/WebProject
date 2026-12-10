
package Steps;

import Pages.LoginPage;
import Pages.DashBoardPage;
import Pages.RegisterPage;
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

        loginPage.clickSubmitButton();
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {

        dashBoardPage = new DashBoardPage(getDriver());

        dashBoardPage.verifyLoginSuccess();
    }

    @When("I select menu option")
    public void i_select_menu_option() {

        dashBoardPage = new DashBoardPage(getDriver());

        dashBoardPage.clickMenu();
    }

    @When("i select logout")
    public void i_select_logout() {

        dashBoardPage.clickLogout();
    }

    @Then("I should be logged out successfully")
    public void i_should_be_logged_out_successfully() {

        RegisterPage registerPage = new RegisterPage(getDriver());

        registerPage.verifyLogoutSuccess();
    }

    @Given("I enter the username")
    public void i_enter_the_username() {

        loginPage = new LoginPage(getDriver());

        loginPage.enterUsername(
                RegisterUserSteps.getRegisteredEmail());
    }
    @Given("I enter the password")
    public void i_enter_the_password() {

        loginPage.enterPassword(
                RegisterUserSteps.getRegisteredPassword());
    }
}
