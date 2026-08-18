import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static constant.Url.URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.is;

public class TestCreateCourier {

    private String login;
    private String password;
    private String firstName;
    private boolean courierWasCreated = false;

@BeforeEach
    public void setUp() {
    RestAssured.baseURI = URL;
    login = "pablo" + UUID.randomUUID().toString().substring(0, 8);
    password = "12345";
    firstName = "Pablo";
    courierWasCreated = false;
}

    @AfterEach
    public void tearDown() {
        if (!courierWasCreated) {
            return;
        }
        // логинимся, чтобы получить id, и удаляем курьера за собой
        Response loginResponse = given()
                .header("Content-type", "application/json")
                .body(new LoginCourier(login, password))
                .when()
                .post("api/v1/courier/login");

        if (loginResponse.statusCode() == 200) {
            int id = loginResponse.jsonPath().getInt("id");
            given()
                    .header("Content-type", "application/json")
                    .when()
                    .delete("api/v1/courier/" + "/" + id);
        }
    }

    @Test
    @DisplayName("Создание курьера")
    public void createNewCourier(){
    CreateCourier createCourier = new CreateCourier(login,password,firstName);
        Response response = given()
            .header("Content-type", "application/json")
            .body(createCourier)
            .when()
            .post("api/v1/courier");
             response.then().statusCode(201)
             .and()
             .body("ok", is(true));
}

@Test
    @DisplayName("Создание двух одинаковых курьеров")
    public void notCreateTwoCouriers(){
    CreateCourier createCourier = new CreateCourier(login, password,firstName);
    given()
            .header("Content-Type", "application/json")
            .body(createCourier)
            .when()
            .post("api/v1/courier")
            .then()
            .statusCode(201)
            .body("ok", is(true));

    courierWasCreated = true;

    Response secondResponse = given()
            .header("Content-type", "application/json")
            .body(createCourier)
            .when()
            .post("api/v1/courier");

    secondResponse.then()
            .assertThat()
            .statusCode(409)
            .and()
            .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
}

    @Test
    @DisplayName("Создание курьера без логина")
    public void cannotCreateCourierWithoutLogin() {
        CreateCourier createCourier = new CreateCourier(null,password, firstName);

        Response response = given()
                .header("Content-type", "application/json")
                .body(createCourier)
                .when()
                .post("api/v1/courier");

        response.then()
                .assertThat()
                .statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Создание курьера без пароля")
    public void cannotCreateCourierWithoutPassword() {
        CreateCourier createCourier = new CreateCourier(login,null,  firstName);

        Response response = given()
                .header("Content-type", "application/json")
                .body(createCourier)
                .when()
                .post("api/v1/courier");

        response.then()
                .assertThat()
                .statusCode(400)
                .and()
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("firstName не обязателен: курьера можно создать без имени")
    public void courierCanBeCreatedWithoutFirstName() {
        CreateCourier createCourier = new CreateCourier(login, password, null);

        Response response = given()
                .header("Content-type", "application/json")
                .body(createCourier)
                .when()
                .post("api/v1/courier");

        response.then()
                .assertThat()
                .statusCode(201)
                .and()
                .body("ok", is(true));

        courierWasCreated = true;
    }
}

