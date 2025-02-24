package Day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;


public class validateResponse {
	
	 @Test
	    public void responseValidation() {
	        // Send the GET request and store the response
	        Response res = given()
	                .contentType("application/json")
	                .when()
	                .get("https://reqres.in/api/users?page=2"); 
	       
	        Assert.assertEquals(res.statusCode(), 200, "Status code is not as expected!");

	        // Validate a specific response field (Example: `page` value)
	        int page = res.jsonPath().getInt("page");
	        Assert.assertEquals(page, 2, "Page number does not match!");

	        // Validate response content type
	        Assert.assertEquals(res.contentType(), "application/json; charset=utf-8", "Content type does not match!");
	    }
}
