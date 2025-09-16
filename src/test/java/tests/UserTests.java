package tests;

import base.BaseTest;
import endpoints.ApiResources;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.User;
import testData.TestDataBuild;

public class UserTests extends BaseTest {

    @Test(description = "Add User Test")
    public void addUserTest() {
        User payload = TestDataBuild.userSetUp();
        Response response = sendPostRequest(payload, ApiResources.POST_USER);
        assertStatusCode(response, 200);
    }
}
