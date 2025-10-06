package utils;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class BasicActions {

    @Step("Create user")
    public Response createUser(CreateUserData createUserData){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(createUserData)
                .post("/api/auth/register");
    }

    @Step("User login")
    public Response userLogin(LoginData loginData){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(loginData)
                .post("/api/auth/login");
    }

    @Step("Update user data")
    public Response updateUser(CreateUserData createUserData, String token){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .and()
                .body(createUserData)
                .patch("/api/auth/user");
    }

    @Step("Update user data without auth token")
    public Response updateUserWithoutToken(CreateUserData createUserData){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(createUserData)
                .patch("/api/auth/user");
    }

    @Step("Create order without authorization")
    public Response createOrderWithoutAuthorization(Order order){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .and()
                .body(order)
                .post("/api/orders");
    }

    @Step("Create order with authorization")
    public Response createOrderWithAutorization(Order order, String token){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Content-type", "application/json")
                .header("Authorization", token)
                .and()
                .body(order)
                .post("/api/orders");
    }

    @Step("Get user orders without authorization")
    public Response getUserOrderWithoutAuthorization(){
        return given()
                .spec(RequestSpec.getSpec())
                .and()
                .get("/api/orders");
    }

    @Step("Get user orders with authorization")
    public Response getUserOrderWithAuthorization(String token){
        return given()
                .spec(RequestSpec.getSpec())
                .header("Authorization", token)
                .and()
                .get("/api/orders");
    }

    @Step("Remove user")
    public void deleteUser(String token){
        given()
                .spec(RequestSpec.getSpec())
                .header("Authorization", token)
                .delete("/api/auth/user")
                .then()
                .statusCode(202);
    }
}
