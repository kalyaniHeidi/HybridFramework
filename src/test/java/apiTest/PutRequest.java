package apiTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class PutRequest {
	@Test
	public void putdata() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		String updateBody = "{\n" +
                "  \"title\": \"Updated Product\",\n" +
                "  \"price\": 59.99,\n" +
                "  \"description\": \"Updated product description\",\n" +
                "  \"category\": \"electronics\",\n" +
                "  \"image\": \"https://i.pravatar.cc\"\n" +
                "}";
		
		given()
        .header("Content-Type", "application/json")
        .pathParams("id", 1)
        .body(updateBody)
    .when()
        .post("/products")
    .then()
        .statusCode(200)
        .body("title", equalTo("updated Product"))
        .body("price", equalTo(59.99f))
        .log().all();

}
}

