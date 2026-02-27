package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import pages.SearchEmployeePage;
import utils.CommonMethods;

public class SearchEmployeeSteps extends CommonMethods {

//SearchEmployeePage searchEmployeePage= new SearchEmployeePage();


    @When("user clicks on PIM option")
    public void user_clicks_on_pim_option() {
        WebElement PIM= driver.findElement(By.xpath("//span[text()='PIM']"));
        PIM.click();
    }
   /* @When("user clicks on employee list option")
    public void user_clicks_on_employee_list_option() {
        WebElement Emp_ID= driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
        Emp_ID.sendKeys("0949");
    }*/
    @When("user enters valid employee id")
    public void user_enters_valid_employee_id() throws InterruptedException {
    //WebElement Emp_ID= driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
      //  Emp_ID.sendKeys("1050");

        sendText("0949", searchEmployeePage.empIdField);

    }
    @When("user clicks on search button")
    public void user_clicks_on_search_button() throws InterruptedException {
   // WebElement searchButton= driver.findElement(By.xpath("//button[normalize-space()='Search']"));
      //  searchButton.click();

        click(searchEmployeePage.searchButton);

    }
    @Then("user should be able to see employee details")
    public void user_should_be_able_to_see_employee_details() {
        System.out.println("Test Passed");

    }


    @When("user enters valid employee name")
    public void userEntersValidEmployeeName() {
       // WebElement Emp_Name= driver.findElement(By.xpath("(//input[contains(@placeholder,'Type for hints')])[1]"));
       // Emp_Name.sendKeys("Almighty");

        sendText("Rob", searchEmployeePage.empNameField);
        click(searchEmployeePage.searchButton);
    }

/*    @And("clears employee ID")
    public void clearsEmployeeID()  {
        WebElement Empl_ID= driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]"));
        Empl_ID.click();
        Empl_ID.sendKeys(Keys.CONTROL + "a");
        Empl_ID.sendKeys(Keys.DELETE);

    }*/
}
