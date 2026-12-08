package Steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AssignRole {


    WebDriver driver;

    @Given("i enter the admin email (.*)$")
    public void i_enter_the_admin_email(String adminEmail) {
        driver.findElement(By.id("login-email")).sendKeys(adminEmail);
    }
    @Given("i enter the admin password (.*)$")
    public void i_enter_the_admin_password(String adminPassword) {
        driver.findElement(By.id("login-password")).sendKeys(adminPassword);
    }
    @Then("i click on the Menu")
    public void i_click_on_the_menu() {
        driver.findElement(By.xpath("//span[text()='Menu']")).click();

    }
    @Then("i click on the Admin Panel")
    public void i_click_on_the_admin_panel() {
        driver.findElement(By.xpath("//span[text()='Admin Panel']")).click();
    }
    @Then("i click on the Users tab")
    public void i_click_on_the_users_tab() {
        driver.findElement(By.xpath("//button[normalize-space(text())='Users']")).click();
    }
    @Then("i search for user by email (.*)$")
    public void i_search_for_user_by_email(String email) {

        driver.findElement(By.xpath("//input[contains(@placeholder,'Search users')]")).sendKeys(email);

    }
    @Then("i click the inactive button to activate the user")
    public void i_click_the_inactive_button_to_activate_the_user() {

        driver.findElement(By.xpath("//button[normalize-space()='❌ Inactive']")).click();

    }
    @When("i click ok on the pop up")
    public void i_click_ok_on_the_pop_up() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());

        driver.switchTo().alert().accept();

    }
    @Then("user should be activated")
    public void user_should_be_activated() {

        driver.findElement(By.xpath("//button[normalize-space()='✅ Active']")).isDisplayed();

    }
    @Then("i click on role down and select Admin role")
    public void i_click_on_role_down_and_select_admin_role() {

        Select role = new Select(driver.findElement(
                By.xpath("//select[option[@value='admin']]")
        ));

        role.selectByValue("admin");
    }
    @When("i click ok on the pop")
    public void i_click_ok_on_the_pop() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.alertIsPresent());

        driver.switchTo().alert().accept();

    }
    @Then("user should be assigned the Admin role successfully")
    public void user_should_be_assigned_the_admin_role_successfully() {

         driver.findElement(By.xpath("//select[option[@value='admin']]")).isDisplayed();
    }

}
