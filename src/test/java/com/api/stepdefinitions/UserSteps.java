package com.api.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UserSteps {

    Response response;
    String baseUrl = "http://localhost:3000/users";
    String userId;

    // ================= GET =================
    @Given("I send GET request to get users")
    public void get_users() {
        response = given()
                .when()
                .get(baseUrl);

        System.out.println(response.asString());
    }

    // ================= POST =================
    @Given("I send POST request to create user")
    public void create_user() {

        String body = "{ \"name\": \"test_user\", \"email\": \"test@gmail.com\", \"role\": \"user\" }";

        response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(baseUrl);

        userId = response.jsonPath().getString("id");

        System.out.println("Created ID: " + userId);
    }

    // ================= PUT =================
    @Given("I send PUT request to update user")
    public void update_user() {
        System.out.println("User ID: " + userId);

        String body = "{ \"name\": \"updated_user\", \"email\": \"updated@gmail.com\", \"role\": \"admin\" }";

        response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put(baseUrl + "/" + userId);
    }

    // ================= DELETE =================
    @Given("I send DELETE request to delete user")
    public void delete_user() {

        response = given()
                .when()
                .delete(baseUrl + "/" + userId);
    }

    // ================= VALIDATION =================
    @Then("I should get status code {int}")
    public void validate_status(int statusCode) {
        response.then().statusCode(statusCode);
    }
}