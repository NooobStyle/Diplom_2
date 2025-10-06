import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.hamcrest.Matcher;

public class UserInfoUpdateSteps {

    @Step("Assert PATCH /api/auth/user response")
    static void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }

}
