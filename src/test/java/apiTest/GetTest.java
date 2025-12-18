package apiTest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

import org.testng.annotations.Test;
import io.restassured.RestAssured;

public class GetTest {

	@Test
	public void getTestApivalidation() {
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		given()
		.header("accept","application/json")
		.queryParam("limit", 5)
		
		.when()
		    .get("/products")
		    
		.then()
		   .statusCode(200)
		   .body("size()", equalTo(5))
		   .body("[0].title", notNullValue())
		   .log().all();
		
	}
	
}
