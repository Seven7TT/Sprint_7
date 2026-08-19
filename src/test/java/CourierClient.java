import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierClient {
    private static final String COURIER_URI
            = "api/v1/courier";
    private static final String LOGIN_URI =
            "api/v1/courier/login";
    public Response create(CreateCourier
                                   createCourier) {
        return given()
                .header("Content-type",
                        "application/json")
                .body(createCourier)
                .when()
                .post(COURIER_URI);
    }
    public Response login(LoginCourier
                                  loginCourier) {
        return given()
                .header("Content-type",
                        "application/json")
                .body(loginCourier)
                .when()
                .post(LOGIN_URI);
    }
    public Response delete(int id) {
        return given()
                .header("Content-type",
                        "application/json")
                .when()
                .delete(COURIER_URI + "/" +
                        id);
    }
}
