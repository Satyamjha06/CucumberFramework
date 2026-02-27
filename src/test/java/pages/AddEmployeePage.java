package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class AddEmployeePage extends CommonMethods {


    @FindBy(xpath = "//input[@name='firstName']")
    public WebElement firstNameLoc;

    @FindBy(xpath="//input[@name='middleName']")
    public WebElement middleNameLoc;

    @FindBy(xpath="//input[@name='lastName']")
    public WebElement lastNameLoc;

    @FindBy(xpath="//button[@type='submit']")
    public WebElement saveButton;

    @FindBy(xpath = "//a[text()='Add Employee']")
    public  WebElement addEmp;



    public AddEmployeePage(){
        PageFactory.initElements(driver,this);
    }

}
