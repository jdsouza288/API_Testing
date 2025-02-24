package rahulshetty;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;

import POJO2.googleMap;
import POJO2.location;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class requestBuilder {
 @Test
	public void googleMap()
	{
		googleMap payload= new googleMap();
		location loc= new location();
		
		payload.setAccuracy(30);
		payload.setName("jjjj");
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
		payload.setLocation(loc);
		RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
		.setContentType(ContentType.JSON).build();
		
	
		
		String rs=given().spec(req)
		
		
		.body(payload).log().all()
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200)
		.extract().response().asString();
		
		System.out.print(rs);
	}
}
