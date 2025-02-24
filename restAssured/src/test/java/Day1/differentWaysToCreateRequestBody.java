package Day1;

import java.io.File;
import java.util.HashMap;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.json.JSONObject;
import org.testng.annotations.Test;

public class differentWaysToCreateRequestBody {

	// @Test
	void createPost_Hashmap() {
		HashMap hm = new HashMap();
		hm.put("name", "jonita");
		hm.put("email", "josdd@gmail.com");
		String roles[] = { "tech lead", "software test enginer" };
		hm.put("roles", roles);

		given().contentType("application/json").body(hm).when().post("http://localhost:3000/users")

				.then().body("name", equalTo("jonita")).statusCode(201).log().all();

	}

	// @Test
	void createPost_json() {
		JSONObject data = new JSONObject();

		data.put("name", "jonita");
		data.put("email", "josdjhgfd@gmail.com");
		String roles[] = { "tech lead", "software test enginer" };
		data.put("roles", roles);

		given().contentType("application/json").body(data.toString()).when().post("http://localhost:3000/users")

				.then().body("name", equalTo("jonita")).statusCode(201).log().all();

	}

	//@Test
	void createPost_pojo() {
		pojo data = new pojo();

		data.setName("jack");
		data.setEmail("jhfxzje@gmail.com");
		data.setIsActive(true);
		String roles[] = { "QE", "SDET" };
		data.setRoles(roles);

		given().contentType("application/json").body(data).when().post("http://localhost:3000/users")

				.then().body("name", equalTo("jack")).statusCode(201).log().all();

	}
	
	@Test
	void createPost_externalJsonfile() {
		 File payloadFile = new File(".\\payload.json");

		given().contentType("application/json").body(payloadFile).when().post("http://localhost:3000/users")

				.then().body("name", equalTo("jack1")).statusCode(201).log().all();

	}

}
