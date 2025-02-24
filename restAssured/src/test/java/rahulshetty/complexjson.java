package rahulshetty;

import io.restassured.path.json.JsonPath;

public class complexjson {
	public static void main(String args[]) {
		JsonPath js= new JsonPath(payload.payload());
		int count=js.getInt("courses.size()");
		System.out.println(count);
		int purchase=js.getInt("dashboard.purchaseAmount");
		System.out.println(purchase);
		String course=js.get("courses[2].title");
		System.out.println(course);
		
		
		for(int i=0;i<count;i++)
		{
			String courseList=js.get("courses["+i+"].title");
			System.out.println(courseList);
			String price=js.get("courses["+i+"].price").toString();
			System.out.println(price);
		}
	}

}