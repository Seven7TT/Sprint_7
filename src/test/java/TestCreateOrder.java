import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static constant.Url.URL;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

import java.util.stream.Stream;

public class TestCreateOrder {

        @BeforeEach
        public void setUp() {
            RestAssured.baseURI = URL;
        }

        // источник параметров для теста
        private static Stream<Arguments> colorProvider() {
            return Stream.of(
                    Arguments.of((Object) new String[]{"BLACK"}),          // один цвет — BLACK
                    Arguments.of((Object) new String[]{"GREY"}),           // один цвет — GREY
                    Arguments.of((Object) new String[]{"BLACK", "GREY"}),  // оба цвета
                    Arguments.of((Object) new String[]{})                  // без цвета
            );
        }

        @ParameterizedTest
        @MethodSource("colorProvider")
        public void orderCreatedWithColor(String[] color) {
            CreateOrder createOrder = new CreateOrder(
                    "Naruto",
                    "Uchiha",
                    "Konoha, 142 apt.",
                    "4",
                    "+7 800 555 35 35",
                    5,
                    "2020-06-06",
                    "Saske, come back to Konoha",
                    color
            );

            given()
                    .header("Content-type", "application/json")
                    .and()
                    .body(createOrder)
                    .when()
                    .post("api/v1/orders")
                    .then()
                    .statusCode(201)
                    .and()
                    .body("track", notNullValue());
        }
}
