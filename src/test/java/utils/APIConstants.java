package utils;

import io.restassured.RestAssured;

public class APIConstants {

    public static final String baseURI = RestAssured.baseURI = "https://www.syntaxhrm.com/web/index.php";


    public static final String CREATE_EMPLOYEE = baseURI+"/api/v2/pim/create_employee";
    public static final String GENERATE_TOKEN = baseURI+"/api/v2/auth/login";
    public static final String GET_ONE_EMPLOYEE = baseURI+"/api/v2/pim/employee/{empNumber}";
    public static final String UPDATE_EMPLOYEE = baseURI+"/updateEmployee.php";
    //rest end points you can add

    public static final String HEADER_CONTENT_TYPE_KEY = "Content-Type";
    public static final String HEADER_CONTENT_TYPE_VALUE = "application/json";
    public static final String HEADER_AUTHORIZATION_KEY = "Authorization";

}
