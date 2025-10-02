package com.Hotel.API.tests;

import com.Hotel.API.base.Base;
import com.Hotel.API.utils.ResponseUtil;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class Delete_user_by_id extends Base {

    @Test(description = "Delete user by id - positive")
    public void deleteUserPositive() {
    	System.out.println("\n===== Running Test: Delete user by id - positive =====");

        String resp = given()
            .spec(reqSpec)
            //.queryParam("userId", "100")
            .log().all()
        .when()
            //.delete("/deleteUser")
        .delete("/deleteUserById/{userId}", 10001)
        .then().log().all()
            .statusCode(anyOf(is(200), is(204)))
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }

    @Test(description = "Delete user by id - negative")
    public void deleteUserNegative() {
    	System.out.println("\n===== Running Test: Delete user by id - negative =====");

        String resp = given()
            .spec(reqSpec)
           // .queryParam("userId", "99999")
            .log().all()
        .when()
           // .delete("/deleteUser")
        .delete("/deleteUserById/{userId}", 99999)
        .then().log().all()
            .statusCode(not(200))
            .extract().asString();

        ResponseUtil.setLastResponse(resp);
    }
}
