import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class Steps {

    WebDriver driver;

    @Given("I am on the home page")
    public void i_am_on_the_home_page() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
            Thread.sleep(5000);

    }
    @And("I click on the login button")
    public void i_click_on_the_login_button() {
        driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();

    }
    @And("I enter the admin username (.*)$")
    public void i_enter_the_admin_username (String username) {
        driver.findElement(By.id("login-email")).sendKeys(username);

    }
    @And("I enter the admin password (.*)$")
    public void i_enter_the_admin_password(String password) {
        driver.findElement(By.id("login-password")).sendKeys(password);

    }
    @When("i click on the submit button")
    public void i_click_on_the_submit_button() throws InterruptedException{
        driver.findElement(By.id("login-submit")).click();
        Thread.sleep(3000);

    }
    @Then("I should be logged in as an admin")
    public void i_should_be_logged_in_as_an_admin() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        boolean isDisplayed = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Welcome']"))).isDisplayed();
        assert isDisplayed;

    }
}
