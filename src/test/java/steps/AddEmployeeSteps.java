package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import Pages.AddEmployeePage;
import Pages.DashboardPage;
import utils.CommonMethods;
import utils.ConfigReader;


import java.io.IOException;
import java.util.List;
import java.util.Map;

import static utils.PageInitializer.addEmployeePage;


public class AddEmployeeSteps extends CommonMethods {
    @When("user enters valid admin username and password")
    public void user_enters_valid_admin_username_and_password() {
        sendText(ConfigReader.read("userName"), loginPage.usernameField);
        sendText(ConfigReader.read("password"), loginPage.passwordField);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        click(loginPage.loginButton);
    }

    @Then("user is able to login successfully")
    public void user_is_able_to_login_successfully() {
        // Asserting that we are on the dashboard
        Assert.assertTrue("Login failed!", driver.getCurrentUrl().contains("dashboard"));
    }

    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
        WebElement pimOption = driver.findElement(By.xpath("//b[text()='PIM']"));
        click(pimOption);
    }

    @When("user clicks on add employee option")
    public void user_clicks_on_add_employee_option() {
        WebElement addEmployeeBtn = driver.findElement(By.id("menu_pim_addEmployee"));
        click(addEmployeeBtn);
    }

    @When("user enters {string} as first name and {string} as last name")
    public void enter_names(String firstName, String lastName) {
        sendText(firstName, addEmployeePage.firstNameloc);
        sendText(lastName, addEmployeePage.lastNameloc);
    }

    @When("user enters {string} as firstname, {string} as middlename and {string} as lastname")
    public void enter_full_names(String fName, String mName, String lName) {
        sendText(fName, addEmployeePage.firstNameloc);
        sendText(mName, addEmployeePage.middleNameloc);
        sendText(lName, addEmployeePage.lastNameloc);
    }

    @When("the user leaves the Employee ID field blank")
    public void clear_id_field() {
        addEmployeePage.employeeIdField.clear();
    }

    @When("user enters {string} as Employee ID")
    public void enter_manual_id(String empId) {
        sendText(empId, addEmployeePage.employeeIdField);
    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {
        click(addEmployeePage.saveButton);
    }

    @Then("user is able to see employee added successfully")
    public void verify_added() {
        System.out.println("Employee added successfully");
    }

    @Then("system generates employee id automatically")
    public void verify_auto_id() {
        String idValue = addEmployeePage.employeeIdField.getAttribute("value");
        Assert.assertFalse("Employee ID was not generated!", idValue.isEmpty());
    }

    @When("user leaves the first name field empty")
    public void leave_first_name_empty() {
        addEmployeePage.firstNameloc.clear();
    }

    @Then("the system should display {string} error under the first name field")
    public void verify_error(String expectedError) {
        String actualError = addEmployeePage.requiredErrorMsg.getText();
        Assert.assertEquals("Error message mismatch!", expectedError, actualError);
    }

    @Then("the employee should not be added successfully")
    public void verify_not_added() {
        // Logic to verify we are still on the "Add Employee" page
        Assert.assertTrue(addEmployeePage.saveButton.isDisplayed());
    }



}
