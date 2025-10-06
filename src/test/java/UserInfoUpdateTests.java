import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.BasicActions;
import utils.CreateUserData;

import java.util.stream.Stream;

import static org.hamcrest.CoreMatchers.equalTo;

public class UserInfoUpdateTests {

    String token;

    private static Stream<Arguments> provideUserData() {
        return Stream.of(
                Arguments.of("test29999", "2234", "test29999@gmail.com"),
                Arguments.of("test29999", null, "test29999@gmail.com"),
                Arguments.of("test29999", "2234", null),
                Arguments.of("test29999", null, null)
        );
    }

    @BeforeEach
    @Step("Prepare data for test")
    public void setUp() {
        CreateUserData createUserData = new CreateUserData("test19999","1234", "test19999@gmail.com");
        BasicActions basicAction = new BasicActions();
        Response response = basicAction.createUser(createUserData);
        UserRegistrationSteps.createUserAssert(response, "success", true, 200);
        token = response.jsonPath().getString("accessToken");
    }

    @ParameterizedTest
    @MethodSource("provideUserData")
    @DisplayName("Check success user data update")
    public void checkSuccessUserUpdate(String name, String password, String email) {
        CreateUserData updateData = new CreateUserData(name, password, email);
        BasicActions action = new BasicActions();
        Response response = action.updateUser(updateData, token);
        UserInfoUpdateSteps.assertResponse(response, 200, "success", equalTo(true));
    }

    @Test
    @DisplayName("Check user data update without authorization")
    public void checkUserUpdateWithoutAuthorization() {
        CreateUserData updateData = new CreateUserData("test29999", "2234", "test29999@gmail.com");
        BasicActions action = new BasicActions();
        Response response = action.updateUserWithoutToken(updateData);
        UserInfoUpdateSteps.assertResponse(response, 401, "message", equalTo("You should be authorised"));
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
