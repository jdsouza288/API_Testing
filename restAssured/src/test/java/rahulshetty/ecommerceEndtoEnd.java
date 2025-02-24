package rahulshetty;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import ecoomerce_POJO.LoginResponse;
import ecoomerce_POJO.login;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;

import java.io.File;

public class ecommerceEndtoEnd {
    @Test
    public void create() {
        login log = new login();

        RequestSpecification req = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .setContentType(ContentType.JSON)
                .build();

        log.setUserEmail("postma1@gmail.com");
        log.setUserPassword("Test@1234");

        RequestSpecification reqLogin = given()
                .relaxedHTTPSValidation()
                .log().all()
                .spec(req)
                .body(log);

        // Debug response
        String rawResponse = reqLogin.when().post("/api/ecom/auth/login").then().log().all().extract().response().asString();
        System.out.println("Raw Login Response: " + rawResponse);

        // Deserialize response
        LoginResponse loginResponse = reqLogin.when().post("/api/ecom/auth/login")
                .then().extract().response().as(LoginResponse.class);

        System.out.println("Token: " + loginResponse.getToken());
        System.out.println("UserId: " + loginResponse.getUserId());

        String token = loginResponse.getToken();
        String userId = loginResponse.getUserId();

        // Add Product
        RequestSpecification addProd = new RequestSpecBuilder()
                .setBaseUri("https://rahulshettyacademy.com")
                .addHeader("authorization", token)
                .build();

        RequestSpecification reqAddProduct = given()
                .log().all()
                .spec(addProd)
                .param("productName", "laptop")
                .param("productAddedBy", userId)
                .param("productCategory", "fashion")
                .param("productSubCategory", "shirts")
                .param("productPrice", "12300")
                .param("productDescription", "lenovo")
                .param("productFor", "men")
                .multiPart("productImage", new File("C:\\Users\\Lenovo\\Downloads\\test.png"));

        String addResponse = reqAddProduct.when()
                .post("/api/ecom/product/add-product")
                .then().log().all()
                .extract().response().asString();

        System.out.println("Add Product Response: " + addResponse);

        JsonPath js = new JsonPath(addResponse);
        String productId = js.getString("productId");
        System.out.println("Product ID: " + productId);
    }
}
