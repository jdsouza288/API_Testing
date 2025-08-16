import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class ADDapi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		
		//im creating the variable and storing my response in it
		String response=given().log().all().
		queryParam("key", "qaclick123").header("Content-Type","application/json")
	    .body(payload.body1())  // i have stored the payload in other clas and called it here 

	    .when().post("maps/api/place/add/json").

	    then()
	    .assertThat().statusCode(200).body("scope", equalTo("APP")).extract().response().asString(); //here you are converting the res[ponse into string format

		System.out.println(response);
		
		//we get the response in form of string , so we need to convert them into json
		JsonPath js= new JsonPath(response);  
		
		//this is how we access the response we get from the apis
		String id=js.getString("place_id");
		System.out.println("id ======"+id);
		
		
		
		
		
		
		//update the Body
		
		given().queryParam("key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "    \"place_id\":\"\",\r\n"
				+ "    \"address \":\"plama grande 65656 test\",\r\n"
				+ "    \"key\":\"qaclick123\"\r\n"
				+ "}")
		.when().put("maps/api/place/add/json")
		
		.then().statusCode(0)
	}

}
