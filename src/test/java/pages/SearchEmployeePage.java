package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.CommonMethods;

public class SearchEmployeePage extends CommonMethods {

    @FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
    public WebElement empIdField;

    @FindBy(xpath="(//input[contains(@placeholder,'Type for hints')])[1]")
    public WebElement empNameField;

    @FindBy(xpath="//button[normalize-space()='Search']")
    public WebElement searchButton;

    public SearchEmployeePage(){
        PageFactory.initElements(driver,this);
    }

}
