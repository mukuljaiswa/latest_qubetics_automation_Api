package com.qubetics.utils;

import io.restassured.response.Response;
import org.testng.Assert;

public class AssertionUtil {

    public static void assertStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status code mismatch!");
    }

    public static void assertBodyNotEmpty(Response response) {
        Assert.assertNotNull(response.getBody(), "Response body is null!");
        Assert.assertFalse(response.asString().isEmpty(), "Response body is empty!");
    }

    public static void assertFieldExists(Response response, String jsonPath) {
        Object value = response.jsonPath().get(jsonPath);
        Assert.assertNotNull(value, "Field '" + jsonPath + "' is missing in response body!");
    }

    // Check if a list at jsonPath has size > 0
    public static void assertListNotEmpty(Response response, String jsonPath) {
        java.util.List<?> list = response.jsonPath().getList(jsonPath);
        Assert.assertNotNull(list, "List at '" + jsonPath + "' is null!");
        Assert.assertTrue(list.size() > 0, "List at '" + jsonPath + "' is empty!");
    }
}
