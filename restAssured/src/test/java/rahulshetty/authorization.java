package rahulshetty;

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class authorization {
	@Test
	public void auth()
	{
		String response= given()
		.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		.formParam("grant_type", "client_credentials")
		.formParam("scope", "trust")
		
		.when().post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token")
		.asString();
		
		System.out.println("========="+response);
		JsonPath js= new JsonPath(response);
		
		String access_Token=js.getString("access_token");
		System.out.println(access_Token);
		
		String res=given().queryParam("access_token", access_Token)
.when().get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").asString();		
	
		System.out.println(res);
	}

}
