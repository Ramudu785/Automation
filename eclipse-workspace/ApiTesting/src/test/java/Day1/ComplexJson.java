package Day1;

import io.restassured.path.json.JsonPath;

public class ComplexJson {
	
	public static void main(String[] args)
	{
		JsonPath js=new JsonPath(PayLoad.CoursePrice());
		 
		//print course size
		
		int size=js.getInt("courses.size()");
		System.out.println("course size:"+size);
		
		//print purchase amount
		
		int totalamount=js.getInt("dashboard.purchaseAmount");
		System.out.println("purchase amount:"+totalamount);
		
		//print first course title
		
		String title=js.getString("courses[0].title");
		System.out.println("course title:"+title);
		
		//print all course tile and prices
		for(int i=0;i<size;i++)
		{
			String ct=js.getString("courses["+i+"].title");
			System.out.print(js.getInt("courses["+i+"].price"));
			System.out.print("title:"+ct);
		}
		for(int i=0;i<size;i++)
		{
			String s=js.getString("courses["+i+"].title");
			if(s.equalsIgnoreCase("RPA"))
			{
				int copy=js.getInt("courses["+i+"].copies");
				System.out.println(copy);
				break;
			}
		}
				
	}

}
