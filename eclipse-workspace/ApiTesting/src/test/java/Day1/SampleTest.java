package Day1;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.response.Response;



public class SampleTest {
	public static void main(String[] args)
	{
		RestAssured.baseURI="https://reqres.in";
		
		Response res=given()
		
		  .when()
		      .get("/api/users/2");
		      
		System.out.println("Statuscode"+res.getStatusCode());
		System.out.println("body:"+res.getBody().asString());
		System.out.println("Time:"+res.getTime());
	  
		   
	}

}
