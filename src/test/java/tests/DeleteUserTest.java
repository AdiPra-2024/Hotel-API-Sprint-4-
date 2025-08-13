package tests;

import org.testng.annotations.Test;



import base.TestBase;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class DeleteUserTest extends TestBase {

    @Test
    public void deleteUserByIdTest() {
        getTest().info("Deleting user with id=10001 (if exists)");
        given()
            .accept("application/json")
        .when()
            .delete("/deleteUserById/10001")
        .then()
            .statusCode(anyOf(equalTo(200), equalTo(204)));
        getTest().pass("deleteUserById validated");
    }

    @Test
    public void deleteUserByInvalidIdTest() {
        // Load invalid ID from JSON file
        Map<String, Object> payload = PayloadBuilder.loadJsonAsMap("testdata/deleteUserByInvalidId.json");
        String invalidUserId = payload.get("userId").toString();

        getTest().info("Attempting to delete invalid user id=" + invalidUserId);

        given()
            .accept("application/json")
        .when()
            .delete("/deleteUserById/" + invalidUserId)
        .then()
            .statusCode(anyOf(equalTo(404), equalTo(400), equalTo(204))) // adjust based on API response
            .body(anyOf(
                hasKey("error"),           // if API returns error JSON
                emptyOrNullString()        // if API returns no body
            ));

        getTest().pass("deleteUserByInvalidId negative scenario validated");
    }
}
