package Day1;



import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class PostRequest {
	
public static void main(String[] args)
	
	
	{
		RestAssured.baseURI="https://reqres.in";
		
		
		
		given()
		        .header("Content-Type", "application/json")
		        
		        .body("{\r\n"
		        		+ "  \"data\": {\r\n"
		        		+ "    \"id\": 2,\r\n"
		        		+ "    \"email\": \"janet.weaver@reqres.in\",\r\n"
		        		+ "    \"first_name\": \"Janet\",\r\n"
		        		+ "    \"last_name\": \"Weaver\",\r\n"
		        		+ "    \"avatar\": \"https://reqres.in/img/faces/2-image.jpg\"\r\n"
		        		+ "  },\r\n"
		        		+ "  \"support\": {\r\n"
		        		+ "    \"url\": \"https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral\",\r\n"
		        		+ "    \"text\": \"Tired of writing endless social media content? Let Content Caddy generate it for you.\"\r\n"
		        		+ "  }\r\n"
		        		+ "}")
		    .when()
		         .post("/api/users")
		       .then().assertThat().statusCode(200);
	}

}
