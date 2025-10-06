import io.qameta.allure.Step;
import io.restassured.response.Response;
import org.hamcrest.Matcher;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class OrderCreationSteps {

    @Step("Assert POST /api/orders response")
    static void assertResponse(Response response, int expectedStatus, String jsonKey, Matcher<?> matcher) {
        response.then()
                .assertThat()
                .body(jsonKey, matcher)
                .and()
                .statusCode(expectedStatus);
    }

    @Step("Assert POST /api/orders response without authorization")
    static void assertResponseWithoutAuth(Response response, int expectedStatus) {
        response.then()
                .statusCode(expectedStatus)
                .body("success", equalTo(true))
                .body("name", notNullValue());

        response.then()
                .body("order", notNullValue())
                .body("order.number", notNullValue());
    }

    @Step("Assert POST /api/orders response with authorization")
    static void assertResponseWithAuth(Response response, int expectedStatus) {
        response.then()
                .body("success", equalTo(true))
                .body("name", notNullValue());

        response.then()
                .body("order", notNullValue())
                .body("order._id", notNullValue())
                .body("order.status", notNullValue())
                .body("order.name", notNullValue())
                .body("order.number", notNullValue())
                .body("order.price", notNullValue());

        response.then()
                .body("order.createdAt", notNullValue())
                .body("order.updatedAt", notNullValue());

        response.then()
                .body("order.owner", notNullValue())
                .body("order.owner.name", equalTo("test19999"))
                .body("order.owner.email", equalTo("test19999@gmail.com"))
                .body("order.owner.createdAt", notNullValue())
                .body("order.owner.updatedAt", notNullValue());

        response.then()
                .body("order.ingredients[0]._id", notNullValue())
                .body("order.ingredients[0].name", notNullValue())
                .body("order.ingredients[0].type", notNullValue())
                .body("order.ingredients[0].proteins", notNullValue())
                .body("order.ingredients[0].fat", notNullValue())
                .body("order.ingredients[0].carbohydrates", notNullValue())
                .body("order.ingredients[0].calories", notNullValue())
                .body("order.ingredients[0].price", notNullValue());

        response.then()
                .body("order.ingredients[0].image", notNullValue())
                .body("order.ingredients[0].image_mobile", notNullValue())
                .body("order.ingredients[0].image_large", notNullValue());

        response.then()
                .body("order.ingredients[0].__v", notNullValue());
    }

}
