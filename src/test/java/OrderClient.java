import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class OrderClient {
    private static final String ORDERS_URI
            = "api/v1/orders";

    public Response getOrders() {
        return given()
                .header("Content-type",
                        "application/json")
                .when()
                .get(ORDERS_URI);
    }

    public Response
    getOrdersByCourierId(int courierId) {
        return given()
                .header("Content-type",
                        "application/json")
                .queryParam("courierId",
                        courierId)
                .when()
                .get(ORDERS_URI);
    }
}
