package tests;

import org.testng.annotations.Test;

import base.TestBase;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class ViewUserTests extends TestBase {

    @Test
    public void viewUserListTest() {
        getTest().info("Calling viewUserList");
        given()
            .accept("application/json")
        .when()
            .get("/viewUserList")
        .then()
            .statusCode(200)
            .body("size()", greaterThan(0));
        getTest().pass("viewUserList returned > 0 users");
    }

    @Test
    public void viewUserByIdTest() {
        getTest().info("Calling viewUserById with id=10001");
        given()
            .accept("application/json")
        .when()
            .get("/viewUserById/10001")
        .then()
            .statusCode(anyOf(equalTo(200), equalTo(204)));
        getTest().pass("viewUserById validated");
    }

    @Test
    public void viewUserByGenderTest() {
        getTest().info("Calling viewUserByGender with Female");
        given()
            .accept("application/json")
        .when()
            .get("/viewUserByGender/Female")
        .then()
            .statusCode(200);
        getTest().pass("viewUserByGender validated");
    }

    @Test
    public void viewUserByInvalidIdTest() {
        // Load invalid ID from JSON file
        Map<String, Object> payload = PayloadBuilder.loadJsonAsMap("testdata/viewUserByInvalidId.json");
        String invalidUserId = payload.get("userId").toString();

        getTest().info("Calling viewUserById with invalid id=" + invalidUserId);

        given()
            .accept("application/json")
        .when()
            .get("/viewUserById/" + invalidUserId)
        .then()
            .statusCode(anyOf(equalTo(404), equalTo(204))) // adapt based on API
            .body(anyOf(
                hasKey("error"),           // API returns error JSON
                emptyOrNullString()        // API returns empty for 204
            ));

        getTest().pass("viewUserByInvalidId validated");
    }
}
