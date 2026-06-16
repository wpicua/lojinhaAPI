package modulos.usuario;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;

public class UsuarioTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "http://165.227.93.41";
        RestAssured.basePath = "/lojinha";
    }
}