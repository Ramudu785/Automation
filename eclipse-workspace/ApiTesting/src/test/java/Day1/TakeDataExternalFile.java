package Day1;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
public class TakeDataExternalFile {
	
	
	@Test
	public void test1() throws IOException
	{
		
		RestAssured.baseURI="http://216.10.245.166";
		
		  String res=given().log().all()
		  
		     .header("Content-Type","application/json")
		     .body(new String(Files.readAllBytes(Paths.get("C:\\Users\\sramudu\\Downloads\\book_info.json"))))
		  
		    .when()
		    
		      .post("Library/Addbook.php")
		    
		      .then().statusCode(200).extract().response().asString();
		
	}

}
