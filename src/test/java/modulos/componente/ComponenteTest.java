package modulos.componente;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ComponenteTest {
    @Test
    public void deveAdicionarComponenteComSucesso() {

        // Login
        String token =
                given()
                        .contentType(ContentType.JSON)
                        .body("""
                        {
                            "usuarionome":"admin",
                            "usuariosenha":"admin"
                        }
                        """)
                        .when()
                        .post("/v2/login")
                        .then()
                        .statusCode(200)
                        .extract()
                        .path("data.token");

        // Cadastro do produto
        Integer produtoId =
                given()
                        .contentType(ContentType.JSON)
                        .header("token", token)
                        .body("""
                        {
                            "produtonome":"Notebook Dell",
                            "produtovalor":3500
                        }
                        """)
                        .when()
                        .post("/v2/produtos")
                        .then()
                        .statusCode(anyOf(is(200), is(201)))
                        .extract()
                        .path("data.id");

        // Adicionar componente
        given()
                .contentType(ContentType.JSON)
                .header("token", token)
                .body("""
                {
                    "componentenome":"Memória RAM",
                    "componentequantidade":2
                }
                """)

                .when()
                .post("/v2/produtos/" + produtoId + "/componentes")

                .then()
                .statusCode(anyOf(is(200), is(201)))
                .body("$", notNullValue());
    }
}

