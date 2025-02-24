package rahulshetty;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import POJO2.googleMap;
import POJO2.location;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class serialization_payload {
	@Test
	public void googleMap()
	{
		googleMap payload= new googleMap();
		location loc= new location();
		
		payload.setAccuracy(30);
		payload.setLanguage("English");
		payload.setPhone_number("9900867675");
		payload.setAddress("test user united lkingsowm 123");
		payload.setWebsite("ww.test@gmail.com");
		List<String> myList= new ArrayList<String>();
		myList.add("shoe pack");
		myList.add("shop");
		payload.setTypes(myList);
		loc.setLat(-67.6666);
		loc.setLng(56.7777);
		
	
		
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String response=given().queryParam("key", "qaclick123")
		.header("Content-Type",
				"application/json")
		
		
		.body(payload).log().all()
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200)
		.extract().response().asString();
		
		System.out.print(response);
//		JsonPath js= new JsonPath(response);
//		String id=js.getString("place_id");
//		System.out.println("======"+id);
		
		
		
	}

}
