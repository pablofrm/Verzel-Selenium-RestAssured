package br.com.pablofrm.verzel.api;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
public class CartApi {
  public Response calculate(String json){
    return given().baseUri("https://verzel-store.qa-test-verzel-store.workers.dev").contentType("application/json").body(json).when().post("/api/carrinho/calcular");
  }
}
