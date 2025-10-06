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

public class GetOrderTests {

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
    @DisplayName("Check get order without authorization")
    public void checkGetOrderWithoutAuth() {
        BasicActions action = new BasicActions();
        Response response = action.getUserOrderWithoutAuthorization();
        GetOrderSteps.assertResponse(response, 401, "message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Check get order with authorization")
    public void checkGetOrderWithAuth() {
        BasicActions action = new BasicActions();
        String[] ingredients = {"61c0c5a71d1f82001bdaaa6d"};
        action.createOrderWithAutorization(new Order(ingredients), token);
        Response response = action.getUserOrderWithAuthorization(token);
        GetOrderSteps.assertOrderListResponse(response, 200);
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
