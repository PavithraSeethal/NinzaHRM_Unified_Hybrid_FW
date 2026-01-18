package com.hrm.ninjahrm.restassuredutility;

import java.util.List;
import static io.restassured.RestAssured.*;
import com.hrm.ninjahrm.fileutility.FileUtility;
import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class RestAssuredUtility {
		
		FileUtility flib = new FileUtility();

			public String getDataOnJsonPath(Response resp , String jsonPath) {
				
				List<Object> list = JsonPath.read(resp.asString(), jsonPath);
				return list.get(0).toString();
			}
			
			public String getDataOnXmlPath(Response resp, String xmlPath) {
				
				return resp.xmlPath().getString(xmlPath);
			}
			
			public boolean verifyDataOnJsonPath(Response resp, String jsonPath, String expectedData) {
				
				List<String> list = JsonPath.read(resp.asString(), jsonPath);
				
				boolean flag = false;
				
				for(String str:list)
				{
					if(str.equals(expectedData))
					{
						System.out.println(expectedData + " is available== PASS ");
						flag=true;
					}
				}
				
				if(flag==false) {
					
					System.out.println(expectedData + " is not available== FAIL ");
				}
				
				return flag;
			}
			
			public String getAccessToken() throws Throwable
			{
				
				String Client_ID = flib.getDataFromPropertiesFile("client_Id");
				String Client_Secret = flib.getDataFromPropertiesFile("client_Secret");
				
				Response resp = given().formParam("client_Id", Client_ID)
										.formParam("client_Secret", Client_Secret)
										.formParam("grant_type", "client_credentials")
								.when()
										.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");
				
							resp.then()
										.log().all();
							
				String token = resp.jsonPath().getString("access_token");
				
				return token;
						
			}
}

