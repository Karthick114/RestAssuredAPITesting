package com.api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.json.simple.JSONObject;
import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.JSON;

public class UserCRUDTest extends BaseTest {

    String username = "testUser" + System.currentTimeMillis();

    @Test(priority = 1)
    public void createUser() {
        JSONObject req = new JSONObject();
        req.put("id", 101);
        req.put("username", username);
        req.put("firstName", "Karthick");
        req.put("lastName", "S");
        req.put("email", "karthick@test.com");
        req.put("password", "pass123");
        req.put("phone", "9876543210");

        Response response = given()
                .contentType(JSON)
                .body(req.toJSONString())
                .when()
                .post("/user");

        Assert.assertEquals(response.getStatusCode(), 200, "Create user failed");
    }

    @Test(priority = 2)
    public void getUser() throws InterruptedException {
        int attempts = 0;
        int statusCode = 0;
        Response response = null;

        // Try 3 times with 3-second delay
        while (attempts < 3) {
            response = given()
                    .when()
                    .get("/user/" + username)
                    .then()
                    .extract().response();

            statusCode = response.getStatusCode();

            if (statusCode == 200) {
                break; // Success
            }

            Thread.sleep(3000); // Wait 3 seconds before retrying
            attempts++;
        }

        Assert.assertEquals(statusCode, 200, "Get user failed after multiple attempts");
        Assert.assertEquals(response.jsonPath().getString("username"), username, "Username mismatch");
    }

    @Test(priority = 3)
    public void updateUser() {
        JSONObject req = new JSONObject();
        req.put("id", 101);
        req.put("username", username);
        req.put("firstName", "Karthick");
        req.put("lastName", "S");
        req.put("email", "updated@test.com");
        req.put("password", "pass456");
        req.put("phone", "1234567890");

        Response response = given()
                .contentType(JSON)
                .body(req.toJSONString())
                .when()
                .put("/user/" + username);

        Assert.assertEquals(response.getStatusCode(), 200, "Update user failed");
    }

    @Test(priority = 4)
    public void deleteUser() throws InterruptedException {
        int attempts = 0;
        int statusCode = 0;
        Response response = null;

        // Try 3 times with 3-second delay
        while (attempts < 3) {
            response = given()
                    .when()
                    .delete("/user/" + username)
                    .then()
                    .extract().response();

            statusCode = response.getStatusCode();

            if (statusCode == 200) {
                break; // Success
            }

            Thread.sleep(3000); // Wait 3 seconds before retrying
            attempts++;
        }

        Assert.assertEquals(statusCode, 200, "Delete user failed after multiple attempts");
    }

}
