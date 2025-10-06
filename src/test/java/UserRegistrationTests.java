import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.BasicActions;
import utils.CreateUserData;

import java.util.stream.Stream;

public class UserRegistrationTests {

    String token;

    private static Stream<Arguments> provideRegistrationData() {
        return Stream.of(
                Arguments.of("test499", null, null),
                Arguments.of("test500", "test@example.com", null),
                Arguments.of("test501", null, "password123"),
                Arguments.of(null, "test@example.com", "password123")
        );
    }

    @ParameterizedTest
    @MethodSource("provideRegistrationData")
    @DisplayName("Сheck unsuccessful account registration without full data")
    public void checkRegistrationWithoutFullData(String name, String email, String password){
        CreateUserData createUserData = new CreateUserData(name, email, password);
        BasicActions basicAction = new BasicActions();
        Response response = basicAction.createUser(createUserData);
        UserRegistrationSteps.createUserAssert(response, "message", "Email, password and name are required fields", 403);
    }

    @Test
    @DisplayName("Сheck successful account registration")
    public void checkSuccessfulRegistration(){
        CreateUserData createUserData = new CreateUserData("test19999","1234", "test19999@gmail.com");
        BasicActions basicAction = new BasicActions();
        Response response = basicAction.createUser(createUserData);
        UserRegistrationSteps.createUserAssert(response, "success", true, 200);
        token = response.jsonPath().getString("accessToken");
    }

    @Test
    @DisplayName("impossible to create two identical couriers")
    public void checkForDuplicateAccount(){
        CreateUserData createUserData = new CreateUserData("test19999","1234", "test19999@gmail.com");
        BasicActions basicAction = new BasicActions();
        Response successResponse = basicAction.createUser(createUserData);
        token = successResponse.jsonPath().getString("accessToken");
        Response response = basicAction.createUser(createUserData);
        UserRegistrationSteps.createUserAssert(response, "success", false, 403);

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
