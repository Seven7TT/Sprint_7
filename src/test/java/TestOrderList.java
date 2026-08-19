import base.Base;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static constant.Url.URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class TestOrderList extends Base {

    private final OrderClient orderClient =
            new OrderClient();

    @Test
    @DisplayName("Проверка списка заказов")
    public void ordersListIsReturnedInResponse() {
        given()
                .header("Content-type", "application/json")
                .when()
                .get("v1/orders?courierId=1")
                .then()
                .statusCode(200)
                .and()
                .body("orders", notNullValue())
                .and()
                .body("orders", instanceOf(java.util.List.class))
                .and()
                .body("orders", everyItem(hasKey("id")))
                .and()
                .body("orders", everyItem(hasKey("firstName")))
                .and()
                .body("orders", everyItem(hasKey("lastName")));

    }

    @Test
    @DisplayName("В ответе присутствует информация о pageInfo")
    public void responsePageInfoReturnedIn() {
        Response response =
                orderClient.getOrders();
        response.then()
                .statusCode(200)
                .and()
                .body("pageInfo",
                        notNullValue())
                .and()
                .body("pageInfo.page",
                        notNullValue())
                .and()
                .body("pageInfo.total",
                        notNullValue())
                .and()
                .body("pageInfo.limit",
                        notNullValue());

    }
}
