package com.qubetics.tests;

import com.qubetics.base.BaseTest;
import com.qubetics.endpoints.ExplorerEndpoints;
import com.qubetics.utils.AssertionUtil;
import com.qubetics.utils.RequestUtil;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class BlocksApiTest extends BaseTest {

    @Test(description = "Get All Blocks")
    public void testGetAllBlocks() {
        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("limit", 6);
        params.put("order", "desc");
        params.put("filterBy", "newest");

        Response response = RequestUtil.get(ExplorerEndpoints.GET_ALL_BLOCKS, params);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }

    @Test(description = "Verify State Sync")
    public void testStateSync() {
        Response response = RequestUtil.get(ExplorerEndpoints.STATE_SYNC);

        AssertionUtil.assertStatusCode(response, 200);
        AssertionUtil.assertBodyNotEmpty(response);
    }
}
