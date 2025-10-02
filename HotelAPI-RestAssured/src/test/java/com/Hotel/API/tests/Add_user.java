package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import com.Hotel.API.utils.ResponseUtil;
import com.Hotel.API.utils.ExcelDataProvider;
import org.testng.Reporter;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;

public class Add_user extends Base {

    @Test(dataProvider = "userData", dataProviderClass = ExcelDataProvider.class, 
          description = "Add a user - data driven positive", priority = 1)
    public void addUserTest(String userId, String emailId, String aadhaar, 
                            String firstName, String lastName, String phoneNumber, String gender) {
        System.out.println("\n===== Running Test: Add User Positive (Data-Driven) =====");
        Reporter.log("Running Test: Add User Positive (Data-Driven)", true);

        String resp = given()
            .spec(reqSpec)
            .header("Content-Type", "application/x-www-form-urlencoded")
            .header("Accept", "application/json")
            .formParam("userId", userId)
            .formParam("emailId", emailId)
            .formParam("aadhaarNumber", aadhaar)
            .formParam("firstName", firstName)
            .formParam("lastName", lastName)
            .formParam("phoneNumber", phoneNumber)
            .formParam("gender", gender)
            .log().all()
        .when()
            .post("/addUser")
        .then().log().all()
            .statusCode(anyOf(is(200), is(201)))
            .body("message", notNullValue())
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }

    @Test(description = "Add user - negative: missing mandatory fields", priority = 2)
    public void addUserNegative() {
        System.out.println("\n===== Running Test: Add User Negative (Missing Fields) =====");
        Reporter.log("Running Test: Add User Negative (Missing Fields)", true);

        String resp = given()
            .spec(reqSpec)
            .contentType(ContentType.URLENC)
            .formParam("firstName", "")
            .log().all()
        .when()
            .post("/addUser")
        .then().log().all()
            .statusCode(not(200))
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }
}
