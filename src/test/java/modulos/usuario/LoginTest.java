package modulos.usuario;

import datFactory.UsuarioDataFactory;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class LoginTest extends UsuarioTest {

    @Test
    public void deveRealizarLoginComSucesso() {

        given()
                //.log() .all()
                .contentType(ContentType.JSON)
                //.body(UsuarioDataFactory.criarUsuarioAdministrador())
                .body("""
                {
                  "usuariologin":"admin",
                  "usuariosenha":"admin"
                }
                """)
        .when() //Qual o metodo
                .post("/v2/login")
                .then()//Validações da respostas
                .assertThat()
                .body("message", equalTo("Usuário adicionado com sucesso"))
                .statusCode(201);
    }

    @Test
    public void deveRealizarLoginComSucesso1() {

        given()
                .contentType(ContentType.JSON)
                .body("""
            {
                "usuariologin":"admin",
                "usuariosenha":"admin"
            }
            """)

                .when()
                .post("/v2/login")

                .then()
                .statusCode(200)
                .body("data.token", notNullValue());
    }

}