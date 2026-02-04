package com.qubetics.tests;

import com.qubetics.base.BaseTest;
import com.qubetics.endpoints.ExplorerEndpoints;
import com.qubetics.utils.AssertionUtil;
import com.qubetics.utils.RequestUtil;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class TokensApiTest extends BaseTest {

    @Test(description = "Get All Tokens")
    public void testGetAllTokens() {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("limit", 10);

        Response response = RequestUtil.get(ExplorerEndpoints.ALL_TOKENS, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }
}
