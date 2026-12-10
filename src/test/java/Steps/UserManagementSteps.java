
package Steps;

import Pages.DashBoardPage;
import Pages.UserManagementPage;

import io.cucumber.java.en.*;
import io.cucumber.java.en.Then;



public class UserManagementSteps extends Base {

    private DashBoardPage dashBoardPage;
    private UserManagementPage userManagementPage;

    @When("I click on the Menu")
    public void i_click_on_the_menu() {

        dashBoardPage = new DashBoardPage(getDriver());

        dashBoardPage.clickMenu();
    }

    @When("I click on the Admin Panel")
    public void i_click_on_the_admin_panel() {

        dashBoardPage.clickAdminPanel();
    }

    @When("I click on the Users tab")
    public void i_click_on_the_users_tab() {

        userManagementPage =
                new UserManagementPage(getDriver());

        userManagementPage.clickUsersTab();
    }

    @When("I search for the newly registered user by email")
    public void i_search_for_the_newly_registered_user_by_email() {

        String email = RegisterUserSteps.getRegisteredEmail();

        System.out.println("Searching for registered user: " + email);

        if (email == null || email.isBlank()) {
            throw new IllegalStateException(
                    "Registered email was not stored successfully");
        }

        userManagementPage.searchUserByEmail(email);
    }

    @When("I click the inactive button to activate the user")
    public void i_click_the_inactive_button_to_activate_the_user() {

        String email = RegisterUserSteps.getRegisteredEmail();

        userManagementPage.activateUser(email);
    }

    @When("I click OK on the pop up")
    public void i_click_ok_on_the_pop_up() {

        userManagementPage.confirmUserActivation();
    }

    @And("The user should be activated")
    public void the_user_should_be_activated() {

        String email = RegisterUserSteps.getRegisteredEmail();

    }

    @And("I select Admin from the role dropdown")
    public void i_select_admin_from_the_role_dropdown() {

        userManagementPage.selectAdminRole();
    }
    @When("the user should be assigned the Admin role successfully")
    public void the_user_should_be_assigned_the_admin_role_successfully() {
        userManagementPage.clickOkOnPopup();
    }
    @When("I select back to website")
    public void i_select_back_to_website() {

        userManagementPage.clickBackToWebsite();
    }
}
