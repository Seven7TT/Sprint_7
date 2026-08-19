import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierClient {

    private static final String COURIER_URI
            = "api/v1/courier";
    private static final String LOGIN_URI =
            "api/v1/courier/login";

    @Step("Создание курьера")
    public Response create(CreateCourier createCourier) {
        return given()
                .header("Content-type", "application/json")
                .body(createCourier)
                .when()
                .post(COURIER_URI);
    }
    @Step("Авторизация курьера")
    public Response login(LoginCourier loginCourier) {
        return given()
                .header("Content-type", "application/json")
                .body(loginCourier)
                .when()
                .post(LOGIN_URI);
    }
    @Step("Удаление курьера по id")
    public Response delete(int id) {
        return given()
                .header("Content-type", "application/json")
                .when()
                .delete(COURIER_URI + "/" + id);
    }
}