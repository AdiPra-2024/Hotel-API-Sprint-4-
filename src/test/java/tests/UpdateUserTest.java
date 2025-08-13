package tests;

import org.testng.annotations.Test;


import base.TestBase;
import io.restassured.http.ContentType;
import utils.PayloadBuilder;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class UpdateUserTest extends TestBase {

    @Test
    public void updateUserNumberTest_validUser() {
        Map<String, Object> payload = PayloadBuilder.loadJsonAsMap("testdata/updateUserData.json");

        getTest().info("Updating user number for userId=" + payload.get("userId"));

        given()
            .contentType(ContentType.URLENC)
            .accept(ContentType.JSON)
            .formParams(payload)
        .when()
            .put("/updateUserNumber")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("[0].userId", equalTo(Integer.parseInt(payload.get("userId").toString())))
            .body("[0].phoneNumber", equalTo(payload.get("phoneNumber")));

        getTest().pass("updateUserNumber validated for valid user");
    }

    @Test
    public void updateUserNumberTest_invalidUser() {
        // Load payload for invalid user from JSON
        Map<String, Object> payload = PayloadBuilder.loadJsonAsMap("testdata/updateUserByInvalidUserId.json");

        getTest().info("Trying to update user number for invalid userId=" + payload.get("userId"));

        given()
            .contentType(ContentType.URLENC)
            .accept(ContentType.JSON)
            .formParams(payload)
        .when()
            .put("/updateUserNumber")
        .then()
            .statusCode(anyOf(is(200), is(404))) // depending on API behavior
            .body(anyOf(
                equalTo("[]"), // case: API returns empty array
                containsString("error"), // case: API returns error message
                containsString("not found") // case: API returns not found message
            ));

        getTest().pass("updateUserNumber validated for invalid user");
    }
}
