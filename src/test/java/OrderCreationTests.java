import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.BasicActions;
import utils.CreateUserData;
import utils.Order;

import static org.hamcrest.CoreMatchers.equalTo;

public class OrderCreationTests {

    String token;

    @BeforeEach
    @Step("Prepare data for test")
    public void setUp() {
        CreateUserData createUserData = new CreateUserData("test19999","1234", "test19999@gmail.com");
        BasicActions basicAction = new BasicActions();
        Response response = basicAction.createUser(createUserData);
        UserRegistrationSteps.createUserAssert(response, "success", true, 200);
        token = response.jsonPath().getString("accessToken");
    }

    @Test
    @DisplayName("Check success order creation without Authorization")
    public void checkSuccessOrderCreationWithoutAuth() {
        String[] ingredients = {"61c0c5a71d1f82001bdaaa6d"};
        Order order = new Order(ingredients);
        BasicActions action = new BasicActions();
        Response response = action.createOrderWithoutAuthorization(order);
        OrderCreationSteps.assertResponseWithoutAuth(response, 200);
    }

    @Test
    @DisplayName("Check success order creation without Authorization")
    public void checkSuccessOrderCreationWithAuth() {
        String[] ingredients = {"61c0c5a71d1f82001bdaaa6d"};
        Order order = new Order(ingredients);
        BasicActions action = new BasicActions();
        Response response = action.createOrderWithAutorization(order, token);
        OrderCreationSteps.assertResponseWithoutAuth(response, 200);
    }

    @Test
    @DisplayName("Check order creation without ingredients")
    public void checkOrderCreationWithoutIngredients() {
        Order order = new Order();
        BasicActions action = new BasicActions();
        Response response = action.createOrderWithoutAuthorization(order);
        OrderCreationSteps.assertResponse(response, 400, "message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Check order creation with incorrect ingredient hash")
    public void checkOrderCreationWithIncorrectHash() {
        String[] ingredients = {"61c0c5a71d1f82001bdaaa34"};
        Order order = new Order(ingredients);
        BasicActions action = new BasicActions();
        Response response = action.createOrderWithoutAuthorization(order);
        OrderCreationSteps.assertResponse(response, 400, "message", equalTo("One or more ids provided are incorrect"));
    }

    @Step("Clean test data after test")
    @AfterEach
    public void deleteUser() {
        BasicActions login = new BasicActions();
        if (token != null) {
            login.deleteUser(token);
        }
    }

}
