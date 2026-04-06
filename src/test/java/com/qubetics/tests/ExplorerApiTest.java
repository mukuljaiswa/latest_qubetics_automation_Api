package com.qubetics.tests;

import com.qubetics.base.BaseTest;
import com.qubetics.endpoints.ExplorerEndpoints;
import com.qubetics.utils.AssertionUtil;
import com.qubetics.utils.RequestUtil;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class ExplorerApiTest extends BaseTest {

    @Test(description = "Verify Current Token Price API")
    public void testCurrentTokenPrice() {
        Response response = RequestUtil.get(ExplorerEndpoints.CURRENT_TOKEN_PRICE);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
        // Assuming response structure, usually has 'price' or 'data'.
        // AssertionUtil.assertFieldExists(response, "price"); // Uncomment once field
        // is known
    }

    @Test(description = "Verify Graph TPS API")
    public void testGraphTPS() {
        Map<String, Object> params = new HashMap<>();
        params.put("interval", "30");
        params.put("time", "daily");

        Response response = RequestUtil.get(ExplorerEndpoints.GRAPH_TPS, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify Graph Coin Price API")
    public void testGraphCoinPrice() {
        Map<String, Object> params = new HashMap<>();
        params.put("interval", "7");
        params.put("time", "d");

        Response response = RequestUtil.get(ExplorerEndpoints.GRAPH_COIN_PRICE, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify Graph Account API")
    public void testGraphAccount() {
        Map<String, Object> params = new HashMap<>();
        params.put("interval", "7");
        params.put("time", "d");

        Response response = RequestUtil.get(ExplorerEndpoints.GRAPH_ACCOUNT, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify Graph Coin Transfer API")
    public void testGraphCoinTransfer() {
        Map<String, Object> params = new HashMap<>();
        params.put("interval", "7");
        params.put("time", "d");

        Response response = RequestUtil.get(ExplorerEndpoints.GRAPH_COIN_TRANSFER, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify Graph TX Fee API")
    public void testGraphTxFee() {
        Map<String, Object> params = new HashMap<>();
        params.put("interval", "7");
        params.put("time", "d");

        Response response = RequestUtil.get(ExplorerEndpoints.GRAPH_TX_FEE, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify Dashboard API")
    public void testDashboard() {
        Response response = RequestUtil.get(ExplorerEndpoints.EXPLORER_DASHBOARD);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    // Adding Contracts here if strict file list is required, or better, creating a
    // new file.
    // I'll create a new file for Contracts as it is cleaner.
}
