package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class View_user_list extends Base {

    @Test(description = "View user list")
    public void viewUserList() {
    	System.out.println("\n===== Running Test: View users List =====");

        given()
            .spec(reqSpec)
            .log().all()
        .when()
            .get("/viewUserList")
        .then()
        .log().all()
            .statusCode(200)
            .body("$", not(empty()));
    }
}
