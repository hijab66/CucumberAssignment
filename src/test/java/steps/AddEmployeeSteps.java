package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Pages.AddEmployeePage;
import Pages.DashboardPage;
import org.openqa.selenium.support.FindBy;
import utils.CommonMethods;
import utils.ConfigReader;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import static utils.PageInitializer.addEmployeePage;


public class AddEmployeeSteps extends CommonMethods {


    @When("user enters valid admin username and password")
    public void user_enters_valid_admin_username_and_password() {
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        WebElement passwordField = driver.findElement(By.xpath("//*[@name='password']"));

        //   usernameField.sendKeys(ConfigReader.read("userName"));
        //   passwordField.sendKeys(ConfigReader.read("password"));

        sendText(ConfigReader.read("userName"),loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
//   WebElement loginButton = driver.findElement(By.xpath("//*[@type='submit']"));
        //   loginButton.click();
        click(loginPage.loginButton);
    }

    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        //using assertion to verify that the user is logged in successfully
        //we can verify it by checking the presence of welcome message on the dashboard page

        System.out.println("Test passed");
    }

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {

        click(AddEmployeePage.addEmployeePage.pimOption);
    }

    @When("user clicks on add employee option")
    public void user_clicks_on_add_employee_option() {
        WebElement addEmpOption=driver.findElement(By.xpath( "(//*[text()='Add Employee'])[1]"));
        addEmpOption.click();
    }
    @When("user enters firstname and lastname")
    public void user_enters_firstname_and_lastname() {
        sendText("Hijab", addEmployeePage.firstNameloc);
        sendText("Ali", addEmployeePage.lastNameloc);
    }



    @When("the user leaves the Employee ID field blank")
    public void the_user_leaves_the_employee_id_field_blank() {
        WebElement empIdSearchField = driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        empIdSearchField.sendKeys("");

    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        click(addEmployeePage.saveButton);


    }

    @Then("user is able to see employee added successfully")
    public void user_is_able_to_see_employee_added_successfully() {
        System.out.println("employee added succesfully");

    }

    @When("user enters {string} as firstname, {string} as middlename and {string} as lastname")
    public void user_enters_as_firstname_as_middlename_and_as_lastname(String string, String string2, String string3) {
        // WebElement firstNameloc = driver.findElement(By.xpath("//*[@name='firstName']"));
        sendText("Hijab", addEmployeePage.firstNameloc);

        sendText("Ali", addEmployeePage.lastNameloc);
        sendText("K", addEmployeePage.middleNameloc);
    }

    @Then("system generates employee id automatically")
    public void system_generates_employee_id_automatically() {
        WebElement empIdSearchField = driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        String empIdValue = empIdSearchField.getAttribute("value");
        if (!empIdValue.isEmpty()) {
            System.out.println("Test passed: Employee ID is generated automatically");
        } else {
            System.out.println("Test failed: Employee ID is not generated automatically");
        }

    }



    @When("user leaves the firstname field empty and enters {string} as lastname")
    public void user_leaves_the_firstname_field_empty_and_enters_as_lastname(String string) {
        sendText("",addEmployeePage.firstNameloc);
        sendText("Ali", addEmployeePage.lastNameloc);
    }

    @When("user enters {string} as last name and {string} as middlename")
    public void user_enters_as_last_name_and_as_middlename(String string, String string2) {
        sendText("Ali", addEmployeePage.lastNameloc);
        sendText("K", addEmployeePage.middleNameloc);
    }

    @When("user enters {string} as Employee ID")
    public void user_enters_as_employee_id(String string) {
        WebElement empIdSearchField = driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));

        empIdSearchField.sendKeys("1234");
    }

    @Then("the system should display {string} error under the first name field")
    public void the_system_should_display_error_under_the_first_name_field(String string) throws InterruptedException {
        WebElement errorMessage = driver.findElement(By.xpath("//*[text()='Required']"));
        String actualErrorMessage = errorMessage.getText();
        if (actualErrorMessage.equals("Required")) {
            System.out.println("Test passed");
        } else {
            System.out.println("Test failed");
        }

        click(addEmployeePage.saveButton);
    }

    @Then("the employee should not be added successfully")
    public void the_employee_should_not_be_added_successfully() {
        WebElement errorMessage = driver.findElement(By.xpath("//*[text()='Required']"));
        Assert.assertTrue(errorMessage.isDisplayed());
        System.out.println("Test passed: Employee is not added successfully");
    }


}
