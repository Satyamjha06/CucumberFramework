package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import utils.CommonMethods;

import java.time.Duration;


public class LoginSteps extends CommonMethods {

    //WebDriver driver;
 // LoginPage loginPage= new LoginPage();

    @Given("user is navigated to HRMS application")
    public void user_is_navigated_to_hrms_application() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://54.198.61.50/web/index.php/auth/login");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

    }
    @When("user enters username and password")
    public void user_enters_username_and_password() {
        // WebElement username=driver.findElement(By.xpath("//input[@name = 'username']"));
        loginPage.usernameField.sendKeys("hrm_user");

        //WebElement password= driver.findElement(By.xpath("//input[@name = 'password']"));
        loginPage.passwordField.sendKeys("Hrm_user@123");
    }
    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
        //WebElement loginButton = driver.findElement(By.xpath("//button[@class= 'oxd-button oxd-button--medium oxd-button--main orangehrm-login-button']"));
        click(loginPage.loginButton);
    }
    @Then("user is successfully logged in")
    public void user_is_successfully_logged_in() {
        Assert.assertTrue(loginPage.dashboardloc.isDisplayed());
        String value=loginPage.dashboardloc.getText();
        Assert.assertEquals("Dashboard",value);
    }

}
