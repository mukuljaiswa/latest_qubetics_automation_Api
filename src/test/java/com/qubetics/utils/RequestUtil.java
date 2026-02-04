package com.qubetics.utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import java.util.Map;
import io.qameta.allure.restassured.AllureRestAssured;

public class RequestUtil {

    private static final AllureRestAssured ALLURE_FILTER = new AllureRestAssured();

    private static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .filter(ALLURE_FILTER)
                .log().all();
    }

    public static Response get(String endpoint) {
        return getRequestSpec()
                .when()
                .get(endpoint)
                .then()
                .log().all() // Log response
                .extract().response();
    }

    public static Response get(String endpoint, Map<String, Object> queryParams) {
        RequestSpecification spec = getRequestSpec();

        if (queryParams != null) {
            spec.queryParams(queryParams);
        }

        return spec.when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();
    }
}
