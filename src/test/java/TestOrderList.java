import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static constant.Url.URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.instanceOf;
import static org.hamcrest.Matchers.notNullValue;

public class TestOrderList {


    @BeforeEach
    public void setUp() {
        RestAssured.baseURI = URL;
    }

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
                .body("orders", instanceOf(java.util.List.class));
    }
}
