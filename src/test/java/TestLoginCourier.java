import base.Base;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static constant.Url.URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TestLoginCourier extends Base {

    private final CourierClient courierClient = new CourierClient();
    private String login;
    private String password;
    private String firstName;
    private int courierId;

    @BeforeEach
    public void setUp() {
        login = "pablo3233" + UUID.randomUUID().toString().substring(0, 8);;
        password = "1234";
        firstName = "Pavel";

        CreateCourier createCourier = new CreateCourier(login, password, firstName);

        courierClient.create(createCourier)
                .then()
                .statusCode(201);
    }

    @AfterEach
    public void tearDown() {
        // логинимся, чтобы получить id, и удаляем курьера за собой
        Response loginResponse = courierClient.login(new LoginCourier(login, password));

        if (loginResponse.statusCode() == 200) {
            int id = loginResponse.jsonPath().getInt("id");
            courierClient.delete(id);
        }
    }

    @Test
    @DisplayName("Успешная авторизация")
    public void courierLogin() {
        LoginCourier loginCourier = new LoginCourier(login, password);

        courierClient.login(loginCourier)
                .then()
                .statusCode(200)
                .and()
                .body("id", notNullValue());
    }


    @Test
    @DisplayName("Авторизация без логина")
    public void courierNoLogin() {
        LoginCourier loginCourier = new LoginCourier(null, password);

        courierClient.login(loginCourier)
                .then()
                .statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация без пароля")
    public void courierNoPassword() {
        LoginCourier loginCourier = new LoginCourier(login, null);

        courierClient.login(loginCourier)
                .then()
                .statusCode(400)
                .and()
                .body("message",
                        equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Авторизация с неверным логином")
    public void courierInvalidLogin() {
        LoginCourier loginCourier = new LoginCourier("Pavel", password);

        courierClient.login(loginCourier)
                .then()
                .statusCode(404)
                .and()
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Авторизация с неверным паролем")
    public void courierInvalidPassword() {
        LoginCourier loginCourier = new LoginCourier(login, "сложно");

        courierClient.login(loginCourier)
                .then()
                .statusCode(404)
                .and()
                .body("message", equalTo("Учетная запись не найдена"));
    }


        @Test
        @DisplayName("Успешная авторизация возвращает id курьера")
        public void successfulLoginReturnsId()
        {
            LoginCourier loginCourier = new LoginCourier(login, password);
            Response response = courierClient.login(loginCourier);
            response.then().statusCode(200);
            int id = response.jsonPath().getInt("id");
            assertNotNull(id);
            assertEquals(true, id > 0);
        }
    }
