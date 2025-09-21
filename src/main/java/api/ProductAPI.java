package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ProductAPI {
	
	    public static void getProductDetails(String productId) {
	        Response res = RestAssured.given()
	                .baseUri("https://fakestoreapi.com/products")
	                .get("/" + productId);
	        System.out.println(res.getStatusCode());
	        System.out.println(res.getBody().asString());
	    }

}
