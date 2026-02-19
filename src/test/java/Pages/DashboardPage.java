package Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import static utils.CommonMethods.driver;


public class DashboardPage  {
    @FindBy(xpath = "//span[text()='PIM']")
    public WebElement pimOption;

    @FindBy(xpath = "//*[text()='Employee List']")
    public WebElement empListOption;

    @FindBy(xpath = "//a[text()='Add Employee']")
    public WebElement addEmpOption;

    @FindBy(xpath="//*[@class='oxd-userdropdown-tab']")
    public static WebElement welcomeScreenLoc;

    public DashboardPage(){
        PageFactory.initElements(driver, this);
    }

}
