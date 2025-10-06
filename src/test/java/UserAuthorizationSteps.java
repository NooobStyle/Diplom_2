import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.hamcrest.Matcher;

public class UserAuthorizationSteps {

    @Step("Assert POST /api/auth/login response")
    static void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }

}
