package base;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

import static constant.Url.URL;

public class Base {

    @BeforeAll
    public static void setUpBase() {
        RestAssured.baseURI = URL;
    }
}
