package com.ninza.hrm.api.employeetest;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.api.pojoclass.EmpolyeePojo;
import com.ninza.hrm.api.pojoclass.ProjectPojo1;
import com.ninzahrm.api.baseclass.BaseAPIClass;
import com.ninzahrm.endpoints.IEndPoint;

public class EmployeeTest extends BaseAPIClass{
	
	@Test
	
	public void addEmployeeTest() throws SQLException, IOException {
			
		

		String projectName="Volvo_"+jUtil.getRandomNumber();
		String username="DeepakKumar_"+jUtil.getRandomNumber();
		
		//API-1==> add a project inside server
		ProjectPojo1 ppj=new ProjectPojo1( "Deepak", projectName,"Created", 0);
		 given()
		
		 	.spec(specReqObj)
			.body(ppj)
		.when()
			.post(IEndPoint.AddProj)
		
		.then()
			.spec(specRespObj)
			.log().all();
		
		
		
		//API-2==> add employee to same project
		//String designation, String dob, String email, String empName, double experience,
//		String mobileNo, String project, String role, String username
		
		EmpolyeePojo empObj=new EmpolyeePojo("Architect", "24/05/1998","sahoodeepu12@gmail.com", username, 
				10,"9990987654", projectName, "ROLE_EMPLOYEE" ,username);
		
		given()
		
	 	.spec(specReqObj)

		.body(empObj)
	.when()
		.post(IEndPoint.AddEmp)
	
	.then()
		.assertThat().statusCode(201)
		.time(Matchers.lessThan(3000L))
		.spec(specRespObj)

		.log().all();
		
		//Verify empname in DB

		boolean flag=dUtil.executeQueryVerifyAndGetData("select * from employee", 5, username);

		 Assert.assertTrue(flag, "Employee in DB is not Verified");

	}
	
	@Test
	
	public void addEmployeeWithoutEmailTest() throws SQLException, IOException {
		
		Random ran=new Random();
		int ranNum = ran.nextInt(60000);
		
		String projectName="Volvo_"+ranNum;
		String username="DeepakKumar_"+ranNum;
		
		//API-1==> add a project inside server
		ProjectPojo1 ppj=new ProjectPojo1( "Deepak", projectName,"Created", 0);
		 given()
		
		 	.spec(specReqObj)
			.body(ppj)
		.when()
			.post(IEndPoint.AddProj)
		
		.then()
			.spec(specRespObj)
			.log().all();
		
		
		
		//API-2==> add employee to same project without emailid
		//String designation, String dob, String email, String empName, double experience,
//		String mobileNo, String project, String role, String username
		
		EmpolyeePojo empObj=new EmpolyeePojo("Architect", "24/05/1998","", username, 10,"9990987654", projectName, "ROLE_EMPLOYEE" ,username);
		
		given()
		
		.spec(specReqObj)
		.body(empObj)
	.when()
		.post(IEndPoint.AddEmp)
	
	.then()
		.assertThat().statusCode(500)
		.spec(specRespObj)


		.log().all();
		
		

	}
	

}
