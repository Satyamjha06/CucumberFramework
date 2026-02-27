package Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import pages.AddEmployeePage;
import utils.CommonMethods;
import utils.ExcelReader;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class AddEmployeeSteps extends CommonMethods {

    //AddEmployeePage addEmployeePage= new AddEmployeePage();


    @When("user clicks on Add Employee option")
    public void user_clicks_on_add_employee_option() {
        //WebElement addEmployeeButton = driver.findElement(By.xpath("//a[text()='Add Employee']"));
        click(addEmployeePage.addEmp);

    }

    @When("user enters firstname middlename and lastname")
    public void user_enters_firstname_middlename_and_lastname() {

       // WebElement firstName = driver.findElement(By.xpath("//input[@name='firstName']"));
        sendText("Raj", addEmployeePage.firstNameLoc);

        //WebElement middleName = driver.findElement(By.xpath("//input[@name='middleName']"));
        sendText("DS", addEmployeePage.middleNameLoc);

        //WebElement lastName = driver.findElement(By.xpath("//input[@name='lastName']"));
        sendText("Singh", addEmployeePage.lastNameLoc);

    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() throws InterruptedException {
        //WebElement saveButton = driver.findElement(By.xpath("//button[@type='submit']"));
        click(addEmployeePage.saveButton);
        Thread.sleep(5000);
    }

    @Then("employee is added successfully")
    public void employee_is_added_successfully() {
        System.out.println("Employee added");
    }

    @And("user enters {string} and {string} and {string}")
    public void userEntersAndAnd(String firstname, String middlename, String lastname) {
       // WebElement firstName = driver.findElement(By.xpath("//input[@name='firstName']"));
       // sendText(firstname, firstName);
        sendText(firstname, addEmployeePage.firstNameLoc);

       // WebElement middleName = driver.findElement(By.xpath("//input[@name='middleName']"));
        //sendText(middlename, middleName);
        sendText(middlename, addEmployeePage.middleNameLoc);
        //WebElement lastName = driver.findElement(By.xpath("//input[@name='lastName']"));
        //sendText(lastname, lastName);
        sendText(lastname, addEmployeePage.lastNameLoc);

    }

    @And("user enters {string} and {string} and {string} values")
    public void userEntersAndAndValues(String firstname, String middlename, String lastname) {

        WebElement firstName = driver.findElement(By.xpath("//input[@name='firstName']"));
        sendText(firstname, firstName);

        WebElement middleName = driver.findElement(By.xpath("//input[@name='middleName']"));
        sendText(middlename, middleName);

        WebElement lastName = driver.findElement(By.xpath("//input[@name='lastName']"));
        sendText(lastname, lastName);
    }

    @When("user enters firstname middlename and lastname values from data table")
    public void user_enters_firstname_middlename_and_lastname_values_from_data_table(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {

        List<Map<String, String>> employeeNames = dataTable.asMaps();
        for (Map<String, String> employee : employeeNames) {

            System.out.println(employee.get("firstName"));
            System.out.println(employee.get("middleName"));
            System.out.println(employee.get("lastName"));

            WebElement firstName = driver.findElement(By.xpath("//input[@name='firstName']"));
            sendText((employee.get("firstName")), firstName);

            WebElement middleName = driver.findElement(By.xpath("//input[@name='middleName']"));
            sendText((employee.get("middleName")), middleName);

            WebElement lastName = driver.findElement(By.xpath("//input[@name='lastName']"));
            sendText((employee.get("lastName")), lastName);

            WebElement saveButton = driver.findElement(By.xpath("//button[@type='submit']"));
            saveButton.click();
            Thread.sleep(5000);

            WebElement addEmployeeButton = driver.findElement(By.xpath("//a[text()='Add Employee']"));
            click(addEmployeeButton);


        }

    }

    @When("user enters multiple employees using excel file")
    public void user_enters_multiple_employees_using_excel_file() throws InterruptedException, IOException {
        List<Map<String, String>> employeeNames = ExcelReader.read();
        for (Map<String, String> employee : employeeNames) {

            System.out.println(employee.get("firstName"));
            System.out.println(employee.get("middleName"));
            System.out.println(employee.get("lastName"));

            WebElement firstName = driver.findElement(By.xpath("//input[@name='firstName']"));
            sendText((employee.get("firstName")), firstName);

            WebElement middleName = driver.findElement(By.xpath("//input[@name='middleName']"));
            sendText((employee.get("middleName")), middleName);

            WebElement lastName = driver.findElement(By.xpath("//input[@name='lastName']"));
            sendText((employee.get("lastName")), lastName);

            WebElement saveButton = driver.findElement(By.xpath("//button[@type='submit']"));
            saveButton.click();
            Thread.sleep(5000);

            WebElement addEmployeeButton = driver.findElement(By.xpath("//a[text()='Add Employee']"));
            click(addEmployeeButton);


        }
    }
}