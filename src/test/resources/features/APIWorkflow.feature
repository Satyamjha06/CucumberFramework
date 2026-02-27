Feature: API


  Background:
    Given a JWT token is generated

  @api
  Scenario: create employee
    Given a request is prepared for creating an employee using API call
    When a POST call is made to create an employee
    Then the status code for this request is 201
    And the employee id "empNumber" is stored as global variable


  @api
  Scenario: Get the created employee
    Given a request is prepared for getting a created employee
    When a GET call is made
    Then the status code for get call is 200

     # And the "employee" data coming from the response should match with actual data.
    #|data.lastName|data.firstName|data.middleName|
    #|John          |Does         |Smith          |


@dynamic
Scenario: create employee with dynamic payload
    Given a request is prepared for creating an employee using API call with dynamic payload
    When a POST call is made to create an employee
    Then the status code for this request is 201


  @moredynamicjson
  Scenario: create employee with dynamic payload
    Given a request is prepared for creating an employee using data "John" , "Cena" , "Felix" , "M" , "1990-01-01", "SDET" values
    When a POST call is made to create an employee
    Then the status code for this request is 201