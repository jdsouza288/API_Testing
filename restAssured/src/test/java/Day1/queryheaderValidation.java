package Day1;
import java.util.HashMap;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class queryheaderValidation {
	@Test
	void testQuesryAndPathparameter()
	{
	https://reqres.in/api/users?page=2
		given()
		.pathParam("mypath", "users")
	.queryParam("page",2)
	.queryParam("id", 5)
	
	.when()
	.get("https://reqres.in/api/{mypath}")
	
	.then().statusCode(200)
	.log().all();
	
	}

}
