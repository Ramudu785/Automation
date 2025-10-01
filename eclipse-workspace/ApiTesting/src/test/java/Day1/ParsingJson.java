package Day1;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;


public class ParsingJson {
	@Test
	public void test()
	{
		String name="ramudu";
		RestAssured.baseURI="https://reqres.in";
		
		String res=given()
		   .when()
		       .get("/api/users/2")
		     .then().extract().response().asString();
		
		System.out.println(res);
		
		JsonPath js=new JsonPath(res);  //convert string to json data
		
		int a=js.getInt("data.id");
		
		String fname=js.getString("data.first_name");
		String lname=js.getString("data.last_name");
		Assert.assertEquals(lname, "Weaver");
		System.out.println(fname);
		System.out.println(lname);
		System.out.println(a);
		
		
		
		
//		given()
//		   .header("Content-Type","application/json")
//		    .body("{\r\n"
//		    		+ "  \"data\": {\r\n"
//		    		+ "    \"id\": 2,\r\n"
//		    		+ "    \"email\": \"janet.weaver@reqres.in\",\r\n"
//		    		+ "    \"first_name\": \""+name+"\",\r\n"
//		    		+ "    \"last_name\": \"Weaver\",\r\n"
//		    		+ "    \"avatar\": \"https://reqres.in/img/faces/2-image.jpg\"\r\n"
//		    		+ "  },\r\n"
//		    		+ "  \"support\": {\r\n"
//		    		+ "    \"url\": \"https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral\",\r\n"
//		    		+ "    \"text\": \"Tired of writing endless social media content? Let Content Caddy generate it for you.\"\r\n"
//		    		+ "  }\r\n"
//		    		+ "}")
//		   .when()
//		       .put("/api/users")
//		      .then().statusCode(200);
	}

}
