package APISteps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.Assert;
import utils.APIConstants;
import utils.APIPayloadConstant;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static io.restassured.RestAssured.given;

public class APIStepsClass {


    static int employee_id;
    String token;
    RequestSpecification request;
    Response response;


    @Given("a JWT token is generated")
    public void a_jwt_token_is_generated() {
        request = given().header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                body("{\n" +
                        "  \"username\": \"hrm_user\",\n" +
                        "  \"password\": \"Hrm_user@123\"\n" +
                        "}");


        response = request.when().post(APIConstants.GENERATE_TOKEN);

        token = "Bearer " + response.jsonPath().getString("data.token");
        System.out.println(token);
    }

    @Given("a request is prepared for creating an employee using API call")
    public void a_request_is_prepared_for_creating_an_employee_using_api_call() {
         request = given().
                header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                header(APIConstants.HEADER_AUTHORIZATION_KEY, token).
                 body("{\n" +
                         "  \"firstName\": \"John\",\n" +
                         "  \"lastName\": \"Does\",\n" +
                         "  \"middleName\": \"Smith\",\n" +
                         "  \"gender\": \"M\",\n" +
                         "  \"birthday\": \"1990-01-15\",\n" +
                         "  \"job_title\": \"SDET\"\n" +
                         "}");

    }

    @When("a POST call is made to create an employee")
    public void a_post_call_is_made_to_create_an_employee() {
         response = request.when().post(APIConstants.CREATE_EMPLOYEE);
    }

    @Then("the status code for this request is {int}")
    public void the_status_code_for_this_request_is(Integer int1) {
        response.then().assertThat().statusCode(201);
        //print your response in the console
        response.prettyPrint();
        //using hamcrest matchers, we validate the response body

    }

    @Then("the employee id {string} is stored as global variable")
    public void the_employee_id_is_stored_as_global_variable(String string) {
        // Write code here that turns the phrase above into concrete actions
        employee_id = response.jsonPath().getInt("data.empNumber");
        System.out.println("EMP ID is "+employee_id);
    }

    //----------------------------------------------------------------------------------------------------------


    @Given("a request is prepared for getting a created employee")
    public void a_request_is_prepared_for_getting_a_created_employee() {
                request = given().
                header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                header(APIConstants.HEADER_AUTHORIZATION_KEY, token).
                pathParam("empNumber", employee_id);
    }

    @When("a GET call is made")
    public void a_get_call_is_made() {
        response = request.when().get(APIConstants.GET_ONE_EMPLOYEE);
    }

    @Then("the status code for get call is {int}")
    public void the_status_code_for_get_call_is(Integer int1) {
        response.then().assertThat().statusCode(200);
        response.prettyPrint();
    }
    @Then("the {int} data coming from the response should match with actual data.")
    public void the_data_coming_from_the_response_should_match_with_actual_data(io.cucumber.datatable.DataTable dataTable) {

        List<Map<String,String>>expectedData = dataTable.asMaps();
        Map<String,String> actualData = response.jsonPath().get("employee");

        for (Map<String,String> map: expectedData){
            Set<String> keys= map.keySet();
            for (String key:keys){
                //values come from feature file

                String expectedValue= map.get(key);

                //value come from employee object
                String actualValue = actualData.get(key);

                Assert.assertEquals(expectedValue, actualValue);
            }
        }
    }




    @Given("a request is prepared for creating an employee using API call with dynamic payload")
    public void a_request_is_prepared_for_creating_an_employee_using_api_call_with_dynamic_payload() {
     /*
        request = given().
                header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                header(APIConstants.HEADER_AUTHORIZATION_KEY, token).
                body(APIPayloadConstant.createEmployeePayload());

      */

        request = given().
                header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                header(APIConstants.HEADER_AUTHORIZATION_KEY, token).
                body(APIPayloadConstant.jsonPayload());
    }



    @Given("a request is prepared for creating an employee using data {string} , {string} , {string} , {string} , {string}, {string} values")
    public void aRequestIsPreparedForCreatingAnEmployeeUsingDataValues(String fn, String ln, String mn, String gender, String birthday, String jobTitle) {
        request = given().
                header(APIConstants.HEADER_CONTENT_TYPE_KEY,APIConstants.HEADER_CONTENT_TYPE_VALUE).
                header(APIConstants.HEADER_AUTHORIZATION_KEY, token).
                body(APIPayloadConstant.jsonPayloadMoreDynamic(fn, ln,mn,gender,birthday,jobTitle));
    }
}
