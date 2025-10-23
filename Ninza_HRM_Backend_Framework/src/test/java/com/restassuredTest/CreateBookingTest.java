package com.restassuredTest;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class CreateBookingTest {
	@Test
	public void createBooking() {
		String reqBody="{\r\n"
				+ "    \"firstname\" : \"rasshmi\",\r\n"
				+ "    \"lastname\" : \"Sahoo\",\r\n"
				+ "    \"totalprice\" : 115,\r\n"
				+ "    \"depositpaid\" : true,\r\n"
				+ "    \"bookingdates\" : {\r\n"
				+ "        \"checkin\" : \"2025-10-18\",\r\n"
				+ "        \"checkout\" : \"2025-10-25\"\r\n"
				+ "    },\r\n"
				+ "    \"additionalneeds\" : \"Breakfast\"\r\n"
				+ "}";	
	Response resp=	given()
			.body(reqBody)
			.contentType(ContentType.JSON)

				.when()
		.post("https://restful-booker.herokuapp.com/booking");  
	    
		
		resp.then().log().all(); 
		int bookId = resp.jsonPath().get("bookingid");
		
		System.out.println("Booking id is: "+bookId);
		
//		API2 create token
		Response tokenresp=given()
		.formParam("username","admin")
		.formParam("password","password123")

		.when()
		.post("https://restful-booker.herokuapp.com/auth");
		
		tokenresp.then().log().all(); 
		 String token = tokenresp.jsonPath().get("token");
		
		System.out.println("token is: "+token);

		
//		API3 update
		
		String reqBody1="{\r\n"
				+ "    \"firstname\" : \"Kasturi\",\r\n"
				+ "    \"lastname\" : \"Sahoo\"\r\n"
				+ "}";
		Response patchresp=given()
		.contentType(ContentType.JSON)
		.cookie("token", token)

		.body(reqBody1)

		.when()
		.patch("https://restful-booker.herokuapp.com/booking/"+bookId);
		patchresp.then().log().all();
		System.out.println("Parial update sccessful");
	}
	
	
	
	

	}


