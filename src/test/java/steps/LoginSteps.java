package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.CommonMethods;
import java.time.Duration;
import java.util.List;

public class LoginSteps extends CommonMethods {
    // public WebDriver driver;
    @Given("user is able to access HRMS application")
    public void user_is_able_to_access_hrms_application() {
        driver = new ChromeDriver();
        driver.get("http://54.198.61.50/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    @When("the user leaves the username field empty")
    public void the_user_leaves_the_username_field_empty() {
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        usernameField.sendKeys("");


    }

    @When("the user enters a valid password")
    public void the_user_enters_a_valid_password() {
        WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));
        passwordField.sendKeys("Hrm_user@123");

    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        WebElement loginButton = driver.findElement(By.xpath("//*[@type='submit']"));
        loginButton.click();

    }

    @Then("the system should display {string} under the username field")
    public void the_system_should_display_under_the_username_field(String Required) {
        WebElement errorMessage = driver.findElement(By.xpath("//div[@class='orangehrm-login-error']"));
        String actualErrorMessage = errorMessage.getText();

        if (errorMessage.isDisplayed() && actualErrorMessage.contains("Required")) {
            System.out.println("Test passed: Error message is displayed correctly");
        } else {
            System.out.println("Test failed: Error message is not displayed correctly");
        }
    }

    @Then("the user should not be logged in")
    public void the_user_should_not_be_logged_in() {
        WebElement loginPanel = driver.findElement(By.xpath("//*[@class='orangehrm-login-container']"));
        Assert.assertTrue(loginPanel.isDisplayed());
        System.out.println("Test passed: User is not logged in");
    }


    @When("the user enters a valid username")
    public void the_user_enters_a_valid_username() {
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        usernameField.sendKeys("hrm_user");

    }

    @When("the user leaves the password field empty")
    public void the_user_leaves_the_password_field_empty() {
        WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));
        passwordField.sendKeys("");

    }

    @Then("the system should display {string} under the password field")
    public void the_system_should_display_under_the_password_field(String Required) {
        WebElement errorMessage = driver.findElement(By.xpath("//div[@class='orangehrm-login-error']"));
        String actualErrorMessage = errorMessage.getText();
        if (errorMessage.isDisplayed() && actualErrorMessage.contains("Required")) {
            System.out.println("Test passed: Error message is displayed correctly");
        } else {
            System.out.println("Test failed: Error message is not displayed correctly");
        }
    }

    @When("the user enters an invalid username or password")
    public void the_user_enters_an_invalid_username_or_password() {
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

        usernameField.sendKeys("test");
        passwordField.sendKeys("testtest");
    }

    @Then("the system should display {string}")
    public void the_system_should_display(String string) {
        WebElement errorMessage = driver.findElement(By.xpath("//*[@class='oxd-text oxd-text--p oxd-alert-content-text']"));
        String actualErrorMessage = errorMessage.getText();
        Assert.assertTrue(actualErrorMessage.contains("Invalid credentials"));
        System.out.println("Test passed: Error message is displayed correctly");
    }

    @Then("the user should remain on the login page")
    public void the_user_should_remain_on_the_login_page() {
        WebElement loginPanel = driver.findElement(By.xpath("//*[@class='orangehrm-login-container']"));
       Assert.assertTrue(loginPanel.isDisplayed());
        System.out.println("Test passed: User remains on the login page");
    }

        @When("the user corrects the username and password to valid credentials")
        public void the_user_corrects_the_username_and_password_to_valid_credentials() {
            WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
            WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

            usernameField.sendKeys("hrm_user");
            passwordField.sendKeys("Hrm_user@123");
        }
        @Then("the user should be logged in successfully")
        public void the_user_should_be_logged_in_successfully() {
            WebElement loginButton = driver.findElement(By.xpath("//button[@type='submit']"));
            loginButton.click();
            Assert.assertTrue(driver.findElement(By.xpath("//*[@class='oxd-text oxd-text--h6 orangehrm-login-title']")).isDisplayed());
            System.out.println("Test passed: User is logged in successfully");


        }






    }




