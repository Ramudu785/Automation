package Day1;

import org.testng.annotations.Test;

import Files.ReusableMethod;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class BookAdd {
	
	@Test
	public void sampleTest()
	{
		RestAssured.baseURI="http://216.10.245.166";
		
	String res=given()
		   .header("Content-Type","application/json").log().all()
		    .body(PayLoad.Addbook("abcd","6767"))
		  .when()
		    .post("Library/Addbook.php")
		     .then().statusCode(200).extract().response().asString();
	
	
	
//	JsonPath js=ReusableMethod.rawToJson(res);
//	String id=js.getString("Msg");
//	System.out.println(id);
		     
		     
		
		
		
	}

}
