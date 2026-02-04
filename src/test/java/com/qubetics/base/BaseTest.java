package com.qubetics.base;

import com.qubetics.utils.ConfigReader;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    @BeforeSuite
    public void setUp() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
        // We can add global request/response specifications here if needed
        // e.g., RestAssured.requestSpecification = ...
    }
}
