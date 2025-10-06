import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import utils.BasicActions;
import utils.CreateUserData;
import utils.LoginData;

import static org.hamcrest.CoreMatchers.equalTo;

public class UserAuthorizationTests {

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
    @DisplayName("Check login with incorrect user")
    public void checkLoginWithWrongPassword() {
        LoginData loginData = new LoginData("test4999@gmail.com", "32132");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        UserAuthorizationSteps.assertResponse(response, 401, "message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Check success login")
    public void checkSuccessLogin() {
        LoginData loginData = new LoginData("test19999@gmail.com", "1234");
        BasicActions login = new BasicActions();
        Response response = login.userLogin(loginData);
        UserAuthorizationSteps.assertResponse(response, 200, "success", equalTo(true));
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
