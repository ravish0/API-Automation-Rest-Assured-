package com.Hotel.API.base;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.RestAssured;

import java.util.Properties;
import java.io.InputStream;

public class Base {
    protected static RequestSpecification reqSpec;
    protected static Properties prop = new Properties();

    static {
        try (InputStream is = Base.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) prop.load(is);
        } catch (Exception e) {
            e.printStackTrace();
        }
        String baseURI = prop.getProperty("base.uri", "https://webapps.tekstac.com/HotelAPI/UserService");
        RestAssured.baseURI = baseURI;
        reqSpec = new RequestSpecBuilder()
                .setBaseUri(baseURI)
                .addHeader("Accept", "application/json")
                .build();
    }
}








