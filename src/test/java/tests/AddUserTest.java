package tests;

import org.testng.annotations.Test;



import base.TestBase;
import io.restassured.http.ContentType;
import utils.PayloadBuilder;
import utils.TokenManager;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;

public class AddUserTest extends TestBase {

    @Test
    public void addUserTest() {
        getTest().info("Loading payload from testdata/addUserData.json");
        Map<String, Object> payload = PayloadBuilder.loadJsonAsMap("testdata/addUserData.json");

        given()
            .auth().oauth2(TokenManager.getAccessToken())
            .contentType(ContentType.URLENC)
            .accept(ContentType.JSON)
            .formParams(payload)
        .when()
            .post("/addUser")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            // Validate the firstName from the payload exists in the response
            .body("firstName", hasItem(payload.get("firstName")));

        getTest().pass("Add user API validated and user found in JSON response");
    }
}
