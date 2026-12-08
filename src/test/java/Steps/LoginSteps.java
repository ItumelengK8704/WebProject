package Steps;

import io.cucumber.java.en.*;



public class LoginSteps extends Base {

    //WebDriver driver;

    @Given("I am on the home page")
    public void i_am_on_the_home_page() {
       /* ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
            Thread.sleep(5000);*/

    }
    @And("I click on the login button")
    public void i_click_on_the_login_button() {
        homePage.clickLoginButton();


    }
    @And("I enter the username (.*)$")
    public void i_enter_the_username (String username) {
        loginPage.enterUserName(username);

    }
    @And("I enter the password (.*)$")
    public void i_enter_the_password(String password) {
        loginPage.enterPassword(password);


    }
    @When("i click on the submit button")
    public void i_click_on_the_submit_button() throws InterruptedException{
      loginPage.clickLoginSubmitButton();
    }
    @Then("I should be logged successfully")
    public void i_should_be_logged_in_successfully() {


    }
}
