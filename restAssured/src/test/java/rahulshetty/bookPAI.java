package rahulshetty;

import io.restassured.RestAssured;

import files.reusable;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;




public class bookPAI {
	

	//@Test(dataProvider="bookdata")
	public void createBook(String isbn, String aisle)
	{
		RestAssured.baseURI="http://216.10.245.166";
		String response=given().header("Content-Type","application/json")
		.body(payload.bookPayload(isbn,aisle))
		.when()
		.post("/Library/Addbook.php")
		.then()
		.log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js=reusable.rawtoJson(response);
		String id=js.get("ID");
		System.out.println("============"+id);
		
	}
	
	
	
	

		@Test
		public void createBook_externalFile() throws IOException
		{
			RestAssured.baseURI="http://216.10.245.166";
			String response=given().header("Content-Type","application/json")
			.body(new String(Files.readAllBytes(Paths.get("C:\\Users\\Lenovo\\Downloads\\bookapi.json"))))
			.when()
			.post("/Library/Addbook.php")
			.then()
			.log().all().assertThat().statusCode(200).extract().response().asString();
			
			JsonPath js=reusable.rawtoJson(response);
			String id=js.get("ID");
			System.out.println("============"+id);
			
		}
		
	
		
		
	
	
	@DataProvider(name="bookdata")
	public Object[][] getData()
	{
		return new Object[][] {{"abc01","001"},{"abc002","002"},{"abc03","003"}};
	}
}
