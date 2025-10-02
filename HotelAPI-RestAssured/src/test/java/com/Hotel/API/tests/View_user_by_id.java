package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import com.Hotel.API.utils.ResponseUtil;

import org.testng.Reporter;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class View_user_by_id extends Base {

    @Test(description = "View user by id - positive")
    public void viewByIdPositive() {
    	System.out.println("\n===== Running Test: View user by id - positive =====");
        String resp = given()
            .spec(reqSpec)
            //.queryParam("userId","10")
            .log().all()
        .when()
        .get("/viewUserById/{userId}", 10002)
        .then()
        .log().all()
            .statusCode(200)
            .body("userId", notNullValue())
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }

    @Test(description = "View user by id - negative")
    public void viewByIdNegative() {
    	System.out.println("\n===== Running Test: View user by id - negative =====");

        String resp = given()
            .spec(reqSpec)
            //.queryParam("userId","99999")
            .log().all()
        .when()
            //.get("/viewUserById")
        .get("/viewUserById/{userId}", 99999)
        .then()
        .log().all()
            //.statusCode(not(200))
        .statusCode(200)
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }
}
