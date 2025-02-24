package rahulshetty;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import files.reusable;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class createRequests {
	public static void main(String args[])
	{
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().queryParam("key", "qaclick123")
		.header("Content-Type",
				"application/json")
		
		.body("{\r\n"
				+ "    \"location\": {\r\n"
				+ "        \"lat\": -38.383494,\r\n"
				+ "        \"lng\": 33.427362\r\n"
				+ "    },\r\n"
				+ "    \"accuracy\": 50,\r\n"
				+ "    \"name\": \"Frontline house\",\r\n"
				+ "    \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "    \"address\": \"29, side layout, cohen 09\",\r\n"
				+ "    \"types\": [\r\n"
				+ "        \"shoe park\",\r\n"
				+ "        \"shop\"\r\n"
				+ "    ],\r\n"
				+ "    \"website\": \"http://google.com\",\r\n"
				+ "    \"language\": \"French-IN\"\r\n"
				+ "}").log().all()
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200)
		.extract().response().asString();
		
		System.out.print(response);
		JsonPath js= new JsonPath(response);
		String id=js.getString("place_id");
		System.out.println("======"+id);
		
		
		
		
		//update - failing due to the issue with API
//		given().queryParam("key", "qaclick123")
//		.body("{\r\n"
//				+ "    \"place_id\":\"55ad0cbf9940739fc39b4c627438dc1c\",\r\n"
//				+ "    \"address \":\"plama grande 65656 test\",\r\n"
//				+ "    \"key\":\"qaclick123\"\r\n"
//				+ "}")
//		.when().put("/maps/api/place/update/json")
//		.then().assertThat().statusCode(200).body("msg",equalTo("Address succssfully updated"));
	
	
	
	// get API
		System.out.println("===============================get request");
		
	String getResponse=given().queryParam("key", "qaclick123")
	.queryParam("place_id", id)
	
	.when().get("/maps/api/place/get/json")
	.then().assertThat().log().all().statusCode(200).extract().response().asString();
	JsonPath js1= reusable.rawtoJson(getResponse);
	
	//JsonPath js1= new JsonPath(getResponse);
			js1.getString("address");
	}

}
