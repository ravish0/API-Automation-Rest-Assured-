package com.Hotel.API.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Auth_code_And_Access_Token {

    private static final String baseURI = "https://webapps.tekstac.com";
    private String authCode;
    private String accessToken;

    @Test
    public void getAuthCodeAndAccessToken() {
        RestAssured.baseURI = baseURI;

        // Step 1: Get auth_code
        Response authResponse = RestAssured
                .given()
                    .contentType("application/x-www-form-urlencoded")
                    .formParam("username", "user1")
                    .formParam("password", "pass123")
                    .log().all()
                .when()
                    .post("/OAuthRestApi/webapi/auth/login")
                .then()
                    .log().all()
                    .statusCode(200)
                    .extract().response();

        authCode = authResponse.jsonPath().getString("auth_code");
        System.out.println("Authentication Code: " + authCode);

        Assert.assertNotNull(authCode, "Auth code should not be null");
        Assert.assertFalse(authCode.isEmpty(), "Auth code should not be empty");

        // Step 2: Get access_token using auth_code
        Response tokenResponse = RestAssured
                .given()
                    .contentType("application/x-www-form-urlencoded")
                    .formParam("auth_code", authCode)
                    .log().all()
                .when()
                    .post("/OAuthRestApi/webapi/auth/token")
                .then()
                    .log().all()
                    .statusCode(200)
                    .extract().response();

        accessToken = tokenResponse.jsonPath().getString("access_token");
        System.out.println("Access Token: " + accessToken);

        Assert.assertNotNull(accessToken, "Access token should not be null");
        Assert.assertFalse(accessToken.isEmpty(), "Access token should not be empty");
    }
}
