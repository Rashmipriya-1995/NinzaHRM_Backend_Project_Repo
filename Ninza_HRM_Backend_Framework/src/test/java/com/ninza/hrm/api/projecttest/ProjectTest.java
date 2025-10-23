package com.ninza.hrm.api.projecttest;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.sql.SQLException;
import org.hamcrest.Matchers;
import org.testng.Assert;

import org.testng.annotations.Test;

import com.ninza.hrm.api.pojoclass.ProjectPojo1;
import com.ninzahrm.api.baseclass.BaseAPIClass;
import com.ninzahrm.endpoints.IEndPoint;


import io.restassured.response.Response;

public class ProjectTest extends BaseAPIClass {
	

	String projectName;
	ProjectPojo1 ppj;
	
	@Test
	public void addSingleProjectWithCreatedTest() throws SQLException, IOException {
		

		String expSuccessMessage="Successfully Added";
		
		projectName="Volvo_"+jUtil.getRandomNumber();
		//String createdBy, String projectName, String status, int teamSize
		
		 ppj=new ProjectPojo1( "Deepak", projectName,"Created", 0);
		
		//Verify the successful message in API layer
		Response resp=given()
		
			.spec(specReqObj)
			.body(ppj)
		.when()
			.post(IEndPoint.AddProj);
		
		resp.then()
			.assertThat().statusCode(201)
			.assertThat().time(Matchers.lessThan(3000L))
			.spec(specRespObj)
			.log().all();
		
		String actMessage=resp.jsonPath().get("msg");
		
		Assert.assertEquals(actMessage, expSuccessMessage);
		
		//Verify the project name in DB layer

		boolean flag=dUtil.executeQueryVerifyAndGetData("select * from project", 4, projectName);
		Assert.assertTrue(flag, "Project in DB is not verified");


	}
	
	// I used same pojo class object 
	
	@Test(dependsOnMethods = "addSingleProjectWithCreatedTest")
	public void createDuplicateProjectTest() throws IOException {
		given()
			.spec(specReqObj)

			.body(ppj)
		.when()
			.post(IEndPoint.AddProj)
		.then()
			.assertThat().statusCode(409)
			.spec(specRespObj)

			.log().all();
		
		
	}
	
	
}


