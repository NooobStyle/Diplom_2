import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.hamcrest.Matcher;

import static org.hamcrest.Matchers.*;

public class GetOrderSteps {

    @Step("Assert GET /api/orders response")
    static void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }

    @Step("Assert GET /api/orders response")
    static void assertOrderListResponse(Response response, int expectedStatus) {
        response.then()
                .statusCode(expectedStatus)
                .body("success", equalTo(true))
                .body("total", notNullValue())
                .body("totalToday", notNullValue());

        response.then()
                .body("orders[0]._id", notNullValue())
                .body("orders[0].name", notNullValue())
                .body("orders[0].status", notNullValue())
                .body("orders[0].number", notNullValue());

        response.then()
                .body("orders[0].createdAt", notNullValue())
                .body("orders[0].updatedAt", notNullValue());

        response.then()
                .body("orders[0].ingredients[0]", notNullValue());
    }

}
