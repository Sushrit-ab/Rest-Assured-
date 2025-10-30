Feature: Validate GET and POST requests using REST Assured

  # Scenario 1: Validate GET Request
  Scenario: Validate GET request response for Beeceptor sample endpoint
    Given the API endpoint for GET request is "https://echo.free.beeceptor.com/sample-request?author=beeceptor"
    When the user sends a GET request
    Then the response status code should be 200
    And the response should contain fields "path", "ip", and "headers"


  # Scenario 2: Validate POST Request
  Scenario: Validate POST request response for Beeceptor sample endpoint
    Given the API endpoint for POST request is "http://echo.free.beeceptor.com/sample-request?author=beeceptor"
    And the payload is loaded from "src/test/resources/payloads/postPayload.json"
    When the user sends a POST request
    Then the response status code should be 200
    And the response should contain customer information, payment details, and product information
