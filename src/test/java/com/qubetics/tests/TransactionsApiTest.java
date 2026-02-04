package com.qubetics.tests;

import com.qubetics.base.BaseTest;
import com.qubetics.endpoints.ExplorerEndpoints;
import com.qubetics.utils.AssertionUtil;
import com.qubetics.utils.RequestUtil;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class TransactionsApiTest extends BaseTest {

    @Test(description = "Get All Transactions with limit 6")
    public void testGetAllTransactionsLimit6() {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("limit", 6);
        params.put("order", "desc");

        Response response = RequestUtil.get(ExplorerEndpoints.GET_ALL_TRANSACTIONS, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
        // Add more assertions if structure is known, e.g.
        // AssertionUtil.assertListNotEmpty(response, "data");
    }

    @Test(description = "Get All Transactions with limit 10")
    public void testGetAllTransactionsLimit10() {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("limit", 10);
        params.put("order", "desc");

        Response response = RequestUtil.get(ExplorerEndpoints.GET_ALL_TRANSACTIONS, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }
}
