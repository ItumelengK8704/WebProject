package Steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterUserSteps {

    WebDriver driver;

    @Given("i am on the home page")
    public void i_am_on_the_home_page() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://ndosisimplifiedautomation.vercel.app/");
        Thread.sleep(5000);
    }

    @Given("i click on the login button")
    public void i_click_on_the_login_button() {
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.xpath("//button[contains(.,'Login')]")).click();
    }

    @Given("i click on sign up here link")
    public void i_click_on_sign_up_here_link() {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       driver.findElement(By.id("signup-toggle")).click();
    }

    @Given("i enter the first name (.*)$")
    public void i_enter_the_first_name_first_name(String firstname) {
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.id("register-firstName")).sendKeys(firstname);

    }

    @Given("i enter the last name (.*)$")
    public void i_enter_the_last_name_last_name(String lastname) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.id("register-lastName")).sendKeys(lastname);
    }

    @Given("i enter the email (.*)$")
    public void i_enter_the_email_email(String email) {
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.findElement(By.id("register-email")).sendKeys(email);
    }

    @Given("i enter the password (.*)$")
    public void i_enter_the_password(String password) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       driver.findElement(By.id("register-password")).sendKeys(password);
    }

    @Given("i enter the confirm password (.*)$")
    public void i_enter_the_confirm_password(String ConfirmPassword) {
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
     driver.findElement(By.id("register-confirmPassword")).sendKeys(ConfirmPassword);
    }

    @Given("i select Do Not Use from the group dropdown")
    public void i_select_from_the_group_dropdown() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement groupDropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//select[@id='register-group']")
                )
        );

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//select[@id='register-group']/option[normalize-space()='Do Not Use (2026)']")
        ));

        Select select = new Select(groupDropdown);
        select.selectByVisibleText("Do Not Use (2026)");

    }

    @When("i click on the Create Account button")
    public void i_click_on_the_button() {

        // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.findElement(By.id("register-submit")).click();

    }

    @Then("i should be registered successfully")
    public void i_should_be_registered_successfully() {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.alertIsPresent());

            driver.switchTo().alert().accept();

        }
}
