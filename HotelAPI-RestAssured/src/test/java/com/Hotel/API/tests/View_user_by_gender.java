package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import com.Hotel.API.utils.ResponseUtil;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class View_user_by_gender extends Base {

    @Test(description = "View users by gender - positive")
    public void viewByGenderPositive() {
    	System.out.println("\n===== Running Test: View users by gender - positive =====");

        String resp = given()
            .spec(reqSpec)
           // .queryParam("gender","Male")
            .log().all()
        .when()
           // .get("/viewUserByGender")
        .get("/viewUserByGender/{gender}", "Female")

        .then()
        .log().all()
            .statusCode(200)
            .body("size()", greaterThanOrEqualTo(0))
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }

    @Test(description = "View users by gender - negative")
    public void viewByGenderNegative() {
    	System.out.println("\n===== Running Test: View users by gender - negative =====");

        String resp = given()
            .spec(reqSpec)
            //.queryParam("gender","UnknownGender")
            .log().all()
        .when()
            //.get("/viewUserByGender")
        .get("/viewUserByGender/{gender}", "UnknownGender")
        .then()
        .log().all()
            .statusCode(not(200))
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }
}
