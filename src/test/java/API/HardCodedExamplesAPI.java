package API;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.equalTo;


@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class HardCodedExamplesAPI {

    String baseURI = RestAssured.baseURI = "https://www.syntaxhrm.com/web/index.php";
    String token = "Bearer aHJtX3VzZXI6MTc3MjIwMzY2ODowNGI0N2MxNjQyOGRlZTU0MDcxNTdkYzc2ZTg5N2IxYQ==";
    static int employee_id;


    @Test
    public void acreateEmployee(){
        //preparing the request
        RequestSpecification request = given().
                header("Content-Type","application/json").
                header("Authorization", token).
                body("{\n" +
                        "  \"firstName\": \"John\",\n" +
                        "  \"lastName\": \"Does\",\n" +
                        "  \"middleName\": \"Smith\",\n" +
                        "  \"gender\": \"M\",\n" +
                        "  \"birthday\": \"1990-01-15\",\n" +
                        "  \"job_title\": \"SDET\"\n" +
                        "}");

        //sending the request
        Response response = request.when().post("/api/v2/pim/create_employee");

        //validating the response
        response.then().assertThat().statusCode(201);
        //print your response in the console
        response.prettyPrint();
        //using hamcrest matchers, we validate the response body

       // response.then().assertThat().body("empNumber", equalTo("1712"));
        response.then().assertThat().body("data.firstName", equalTo("John"));
        response.then().assertThat().body("data.lastName", equalTo("Does"));
        response.then().assertThat().body("data.middleName", equalTo("Smith"));
        response.then().assertThat().header("Connection", equalTo("keep-alive"));

        //storing the employee id
       //employee_id =  response.jsonPath().getString("data.empNumber");
        employee_id = response.jsonPath().getInt("data.empNumber");
       System.out.println(employee_id);
    }


    @Test
    public void bgetCreatedEmployee(){

        //preparing the request
        RequestSpecification request = given().
                header("Content-Type","application/json").
                header("Authorization", token).
                pathParam("empNumber", employee_id);

        Response response = request.when().get("/api/v2/pim/employee/{empNumber}");

        response.then().assertThat().statusCode(200);
        response.prettyPrint();

    }


  @Test
    public void cUpdateEmployee(){

        //preparing the request
        RequestSpecification request = given().
                header("Content-Type","application/json").
                header("Authorization", token).
                pathParam("empNumber", employee_id).

                body("{\n" +
                        "  \"firstName\": \"John\",\n" +
                        "  \"lastName\": \"D\",\n" +
                        "  \"middleName\": \"S\",\n" +
                        "  \"gender\": \"M\",\n" +
                        "  \"birthday\": \"1990-01-15\",\n" +
                        "  \"job_title\": \"SDET\"\n" +
                        "}");

        System.out.println("Employee ID = " + employee_id);
        //sending the request
        Response response = request.when().put("/api/v2/pim/employee/{empNumber}");

        //validate the response
        response.then().assertThat().statusCode(200);
       // response.then().assertThat().body("Message", equalTo("Employee updated successfully"));
         }
@Test
    public void dDeleteEmployee(){

    RequestSpecification request = given().
            header("Content-Type","application/json").
            header("Authorization", token).

             body("{\n" +
                     "  \"ids\": [\n" +
                     "    " + employee_id +"\n" +
                     "  ]\n" +
                     "}");

    Response response = request.when().delete("/api/v2/pim/employees");
    response.then().assertThat().statusCode(200);
    response.prettyPrint();


}


}
