import io.qameta.allure.Step;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class OrderClient {

    private static final String ORDERS_URI
            = "api/v1/orders";

    @Step("Получение списка заказов")
    public Response getOrders() {
        return given()
                .header("Content-type", "application/json")
                .when()
                .get(ORDERS_URI);
    }
    @Step("Получение списка заказов по courierId")
    public Response
    getOrdersByCourierId(int courierId) {
        return given()
                .header("Content-type", "application/json")
                .queryParam("courierId", courierId)
                .when()
                .get(ORDERS_URI);
    }
    @Step("Получение списка заказов спараметрами фильтрации")
    public Response getOrders(Map<String, Object> queryParams) {
        return given()
                .header("Content-type", "application/json")
                .queryParams(queryParams)
                .when()
                .get(ORDERS_URI);
    }
    @Step("Создание заказа")
    public Response create(CreateOrder createOrder) {
        return given()
                .header("Content-type", "application/json")
                .body(createOrder)
                .when()
                .post(ORDERS_URI);
    }
}