package com.api.automation.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ApiRequestSteps {

    private String endpoint;
    private Response response;
    private String payload;

    // ---------- GET Request ----------

    @Given("the API endpoint for GET request is {string}")
    public void the_api_endpoint_for_get_request_is(String url) {
        endpoint = url;
    }

    @When("the user sends a GET request")
    public void the_user_sends_a_get_request() {
        response = RestAssured.get(endpoint);
        response.then().log().all();
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer expectedStatus) {
        assertThat(response.getStatusCode(), equalTo(expectedStatus));
    }

    @Then("the response should contain fields {string}, {string}, and {string}")
    public void the_response_should_contain_fields_and(String field1, String field2, String field3) {
        String body = response.getBody().asString();
        assertThat(body, containsString(field1));
        assertThat(body, containsString(field2));
        assertThat(body, containsString(field3));
    }

    // ---------- POST Request ----------

    @Given("the API endpoint for POST request is {string}")
    public void the_api_endpoint_for_post_request_is(String url) {
        endpoint = url;
    }

    @And("the payload is loaded from {string}")
    public void the_payload_is_loaded_from(String filePath) throws IOException {
        payload = new String(Files.readAllBytes(Paths.get(filePath)));
    }

    @When("the user sends a POST request")
    public void the_user_sends_a_post_request() {
        RequestSpecification request = RestAssured.given();
        request.header("Content-Type", "application/json");
        response = request.body(payload).post(endpoint);
        response.then().log().all();
    }

    @Then("the response should contain customer information, payment details, and product information")
    public void the_response_should_contain_customer_payment_and_product_info() {
        String body = response.getBody().asString();
        assertThat(body, containsString("customer"));
        assertThat(body, containsString("payment"));
        assertThat(body, containsString("items"));
    }
}
