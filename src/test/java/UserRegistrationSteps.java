import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.hamcrest.CoreMatchers.equalTo;

public class UserRegistrationSteps {

    @Step("Assert POST /api/auth/register response")
    public static <T> void createUserAssert(Response response, String jsonKey, T jsonValue, int expectedStatus){
        response.then().assertThat()
                .body(jsonKey, equalTo(jsonValue))
                .and()
                .statusCode(expectedStatus);
    }

}
