package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import com.Hotel.API.utils.ResponseUtil;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.restassured.http.ContentType;

public class Update_user extends Base {

    @Test(description = "Update user - positive", priority = 1)
    public void updateUserPositive() {
    	System.out.println("\n===== Running Test: Update user - positive =====");

        String payload = "userId=10002&phoneNumber=9998887776";

        String resp = given()
                .spec(reqSpec)
                .contentType(ContentType.URLENC)
                .body(payload)
                .log().all()
            .when()
                .put("/updateUserNumber")
            .then()
                .log().all()
                .statusCode(anyOf(is(200), is(201)))
                .body("message", notNullValue())
                .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }

    @Test(description = "Update user - negative: invalid id", priority = 2)
    public void updateUserNegative() {
    	System.out.println("\n===== Running Test: Update user - negative =====");

        String payload = "userId=99999&firstName=NoOne";

        String resp = given()
                .spec(reqSpec)
                .contentType(ContentType.URLENC)
                .body(payload)
                .log().all()
            .when()
                .put("/updateUserNumber")
            .then()
                .log().all()
                .statusCode(not(200))
                .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }
}
