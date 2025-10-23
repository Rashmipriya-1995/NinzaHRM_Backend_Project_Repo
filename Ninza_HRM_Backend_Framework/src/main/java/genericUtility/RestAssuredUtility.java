package genericUtility;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.List;

import com.jayway.jsonpath.JsonPath;

import io.restassured.response.Response;

public class RestAssuredUtility {
	
	FileUtility fUtil=new FileUtility();
	
	/**
	 * get the Json data from based on json complex xpath
	 * @param resp
	 * @param jsonXpath
	 * @return
	 */
	public String getDataOnJsonPath(Response resp, String jsonXpath) {
		List<Object> list = JsonPath.read(resp.asString(), jsonXpath);
		return list.get(0).toString();
		
	}
	
	/**
	 * get the xml data from based on xml complex xpath
	 * @param resp
	 * @param xmlXpath
	 * @return
	 */

	public String getDataOnXmlPath(Response resp, String xmlXpath) {
		return resp.xmlPath().get(xmlXpath);
		
	}
	
	/**
	 * Verify the data in json body based jsonpath
	 * @param resp
	 * @param jsonXpath
	 * @param expectedData
	  * @return
	 */
	public boolean VerifyDataOnJsonPath(Response resp, String jsonXpath, String expectedData)
	{
		List<String> list = JsonPath.read(resp.asString(), jsonXpath);
		boolean flag=false;
		for(String str:list) {
			if(str.equals(expectedData)) {
				System.out.println(expectedData+ " is available====>PASS");
				flag=true;
			}
		}
		if(flag==false) {
			System.out.println(expectedData+ " is not available====>PASS");
		}
		return flag;
	}
	
	public String getAccessToken() throws IOException {
		Response resp = given()
				.formParam("client_id", fUtil.getDataFromPropertiesFile("client_id"))
				.formParam("client_secret",fUtil.getDataFromPropertiesFile("client_secret") )
				.formParam("grant_type", fUtil.getDataFromPropertiesFile("grant_type"))

				.when()

		 		.post("http://49.249.28.218:8180/auth/realms/ninza/protocol/openid-connect/token");

		resp.then()

				.log().all();

		// capture token from response

		String token = resp.jsonPath().get("access_token"); //here every time will generate different different token and expire time will be 5 mins
		return token;

	}
	

} 
