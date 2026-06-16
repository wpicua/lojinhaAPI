package modulos.produto;

import Pojo.ComponentePojo;
import Pojo.ProdutoPojo;
import Pojo.UsuarioPojo;
import datFactory.ProdutoDataFactory;
import datFactory.UsuarioDataFactory;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

@DisplayName("Testes de API Rest do modulo de Produto")
public class ProdutoTest {
    private String token;

    @BeforeEach //antes de cada metodo (testar API) faça algo
    public void beforeEach () {
        // Configurando os dados da API Rest da Lojinha
        baseURI = "http://165.227.93.41";
        //port = 8080;
        basePath = "/lojinha";

        // Obter o token do usuario admin
        this.token = given()
                .contentType(ContentType.JSON)
                .body(UsuarioDataFactory.criarUsuarioAdministrador())
            .when()
                .post("/v2/login")
            .then()
                .extract()
                .path("data.token");
    }

    @Test
    @DisplayName("Validar que o valor do produto é igual a 0.00 não é permitido")
    public void testValidarLimiteZeradoProibidoValorProduto () {
        // Tentar inserir um produto com valor 0.00 e validar se a mensagem foi apresentada com status code 422
        given()//Qual o dado do corpo
                .contentType(ContentType.JSON)
                .header("token", this.token)
                .body(ProdutoDataFactory.criarProdutoComumComOValorIgualA(0.00))
        .when() //Qual o metodo
                .post("/v2/produtos")
        .then()//Validações da respostas
                .assertThat()
                    .body("error", equalTo("O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00"))
                    .statusCode(422);
    }

    @Test
    @DisplayName("Validar que o valor do produto é igual a 7000.01 não é permitido")
    public void testValidarLimitesMaiorSeteMilProibidoValorProduto () {
        // Tentar inserir um produto com valor 0.00 e validar se a mensagem foi apresentada com status code 422
        given()
                .contentType(ContentType.JSON)
                .header("token", this.token)
                .body(ProdutoDataFactory.criarProdutoComumComOValorIgualA(7000.01))
                .when()
                    .post("/v2/produtos")
                .then()
                    .assertThat()
                .body("error", equalTo("O valor do produto deve estar entre R$ 0,01 e R$ 7.000,00"))
                .statusCode(422);
    }

    @Test
    @DisplayName("Validar que o valor do produto é superior a 0.01 é permitido")
    public void testValidarValorProdutoMaiorZero () {
        // Tentar inserir um produto com valor 0.01 (limite) e validar se a mensagem foi apresentada com status code 201
        given()//Qual o dado do corpo
                .contentType(ContentType.JSON)
                .header("token", this.token)
                .body(ProdutoDataFactory.criarProdutoComumComOValorIgualA(0.01))
                .when() //Qual o metodo
                    .post("/v2/produtos")
                .then()//Validações da respostas
                    .assertThat()
                .body("message", equalTo("Produto adicionado com sucesso"))
                .statusCode(201);
    }

    @Test
    @DisplayName("Validar que o valor do produto é igual 7000.00 é permitido")
    public void testValidarValorProdutoIgualSeteMil () {
        // Tentar inserir um produto com valor 7000.00 (limite) e validar se a mensagem foi apresentada com status code 201
        given()//Qual o dado do corpo
                .contentType(ContentType.JSON)
                .header("token", this.token)
                .body(ProdutoDataFactory.criarProdutoComumComOValorIgualA(7000.00))
                .when() //Qual o metodo
                .post("/v2/produtos")
                .then()//Validações da respostas
                .assertThat()
                .body("message", equalTo("Produto adicionado com sucesso"))
                .statusCode(201);
    }

}
