import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import files.payload;

public class Basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="https://rahulshettyacademy.com";
		given().log().all().
		queryParam("key", "qaclick123").header("Content-Type","application/json")
	    .body(payload.body1())  // i have stored the payload in other clas and called it here 

	    .when().post("maps/api/place/add/json").

	    then().log().all()
	    .assertThat().statusCode(200).body("scope", equalTo("APP"));
	}

}
