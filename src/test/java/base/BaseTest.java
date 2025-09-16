package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import lombok.extern.slf4j.Slf4j;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.*;
import services.BaseService;

import java.io.IOException;
import java.lang.reflect.Method;

@Slf4j
public class BaseTest {

    protected static ExtentReports extent;
    protected ExtentTest test;

    protected BaseService baseService;
    protected RequestSpecification requestSpec;

    @BeforeSuite(alwaysRun = true)
    public void setup() {
        log.info("--------------------SETUP----------------------");

        extent = new ExtentReports();
        ExtentSparkReporter spark = new ExtentSparkReporter("target/test-output/ExtentReport.html");
        extent.attachReporter(spark);

        log.info("Creating Extent Report");
    }

    @BeforeMethod()
    public void beforeTest(Method method) throws IOException {
        log.info("--------------------BEFORE_TEST----------------------");
        String testCaseName = method.getAnnotation(Test.class).description();
        log.info("Starting test case: {}", testCaseName);
        test = extent.createTest(testCaseName);

        // group by class name
        String className = method.getDeclaringClass().getSimpleName();
        test.assignCategory(className);

        baseService = new BaseService();
        requestSpec = baseService.requestSpecification();
    }

    @AfterMethod()
    public void afterTest(Method method, ITestResult result) {
        log.info("--------------------AFTER_TEST----------------------");
        log.info("Test execution complete for: {}", method.getAnnotation(Test.class).description());
        String status = "";
        if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
            status = "PASSED";
        } else if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test failed: " + result.getThrowable().getMessage());
            status = "FAILED";
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped");
            status = "SKIPPED";
        }
        log.info("Test status: {}", status);
    }

    @AfterSuite(alwaysRun = true)
    public void teardown() {
        log.info("--------------------TEAR_DOWN----------------------");
        log.info("All test execution is completed, see results below");
        if (extent != null) {
            extent.flush();
            log.info("Extent Report generated");
        }
    }

    protected Response sendPostRequest(Object payload, String endpoint) {
        Response res = requestSpec.body(payload).log().body().when().post(endpoint);
        res.then().log().all();
        return res;
    }

    protected void assertStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Unexpected status code");
    }

}
