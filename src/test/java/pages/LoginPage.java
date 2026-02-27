package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class LoginPage extends CommonMethods {

    @FindBy(xpath = "//input[@name = 'username']")
    public WebElement usernameField;

    @FindBy(xpath="//input[@name = 'password']")
    public WebElement passwordField;

    @FindBy(xpath="//button[@type='submit']")
    public WebElement loginButton;

    @FindBy(id="welcome")
    public WebElement welcomeMessageLoc;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    public  WebElement dashboardloc;

    public LoginPage(){
        PageFactory.initElements(driver, this);
    }

}
