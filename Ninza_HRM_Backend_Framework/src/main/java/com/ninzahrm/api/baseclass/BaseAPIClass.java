package com.ninzahrm.api.baseclass;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import genericUtility.DatabaseUtility;
import genericUtility.FileUtility;
import genericUtility.JavaUtility;
import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseAPIClass {
	public JavaUtility jUtil=new JavaUtility();
	public FileUtility fUtil=new FileUtility();
	public DatabaseUtility dUtil=new DatabaseUtility();
	public static RequestSpecification specReqObj;
	public static ResponseSpecification specRespObj;
	String token="sgfhgshgfhghsjhfhsjfhhshjh";
	@BeforeSuite
	public void configBS() throws SQLException, IOException {
		dUtil.getDbConnection();
		System.out.println("*****DB connected******");
		RequestSpecBuilder builder=new RequestSpecBuilder();
		builder.setContentType(ContentType.JSON);
//		builder.setAuth(basic("username", "password"));
		builder.setAuth(oauth2(token));
//		builder.setAuth(oauth2(token));//we can call from file utility developer approach
		//		builder.setAuth(oauth2(fUtil.getDataFromPropertyFile));



//		builder.addHeader("", "");
		builder.setBaseUri(fUtil.getDataFromPropertiesFile("BaseURI"));
		specReqObj = builder.build();
		
		ResponseSpecBuilder resBuilder=new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specRespObj = resBuilder.build();


	}

	@AfterSuite
	public void configAS() throws SQLException {
		dUtil.closeDbConnection();
		System.out.println("******DB disconnected*******");

	}

}
