package FERP.apis;

import FERP.pojos.ProductData;
import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserManagmentAPI {

    private RequestSpecification requestSpecification;

    private static final String CREATE_ACCOUNT_ENDPOINT = "/createAccount";
    private static final String DELETE_ACCOUNT_ENDPOINT = "/deleteAccount";

    // الـ Constructor أصبح فارغاً تماماً ومباشراً
    public UserManagmentAPI() {
        this.requestSpecification = Builder.getJsonSpec();
    }

    @Step("Create User Account")
    public Response createUser(ProductData userData) {
        return RestAssured.given()
                .spec(requestSpecification)
                .body(userData)
                .when()
                .post(CREATE_ACCOUNT_ENDPOINT)
                .then()
                .extract().response();
    }
}