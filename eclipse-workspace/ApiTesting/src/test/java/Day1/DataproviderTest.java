package Day1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class DataproviderTest {
	
	@Test(dataProvider="Bookdata")
	public void TestMul(String isbn,String asial)
	{
		RestAssured.baseURI="http://216.10.245.166";
		
		String response=given().log().all()
		  .header("Content-Type","application/json")
		   .body(PayLoad.Addbook(isbn,asial))
		
		  .when()
		   
		     .delete("Library/Addbook.php")
		     
		     .then().extract().response().asString();
	}
	
	
	//Array-->Collection of elements
	//Muldimentional Array--->Collection of Arrays
	
	@DataProvider(name="Bookdata")
	public Object[][] getdata()
	{
		return new Object[][]
				{
			{"ram1","123"},
			{"ram2","456"},
			{"ram3","789"}
				};
	}

}
