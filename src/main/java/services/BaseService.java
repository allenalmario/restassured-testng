package services;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static utils.Utils.getGlobalValue;

public class BaseService {

    private RequestSpecification req;

    public RequestSpecification requestSpecification() throws IOException {
        req = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUri"))
                .setContentType(ContentType.JSON).build();
        return req = given().spec(req);
    }

}
