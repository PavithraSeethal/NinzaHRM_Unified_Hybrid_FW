package com.hrm.ninjahrm.createproject;

import static io.restassured.RestAssured.given;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.ninjahrm.basetest.BaseClass;
import com.hrm.ninjahrm.endpoints.IEndPoints;
import com.hrm.ninjahrm.objectrepository.DashboardPage;
import com.hrm.ninjahrm.objectrepository.ProjectsPage;

import io.restassured.response.Response;

public class CreateProject_1_Test extends BaseClass {
	@Test
	public void createProjectInUITest() throws Throwable {

		String projectName = eLib.getDataFromExcel("Projects", 1, 0) + jLib.getRandomNumber(100);
		String createdBy = eLib.getDataFromExcel("Projects", 1, 1);
		String status = eLib.getDataFromExcel("Projects", 1, 2);

//create project in UI		
		DashboardPage dp = new DashboardPage(driver);
		ProjectsPage pp = new ProjectsPage(driver, wLib);

		dp.getProjectsLink().click();
		pp.createProject(projectName, createdBy, status);

		String projectId = driver.findElement(By.xpath("//tbody/tr/td[text()='" + projectName + "']/preceding-sibling::td")).getText();
	    String actprojectName = driver.findElement(By.xpath("//tbody/tr/td[text()='" + projectName + "']")).getText();
		
	    Assert.assertEquals(actprojectName, projectName,projectName+" is not created successfully");
	    System.out.println(projectName+" is created successfully");
		

//get project details using backend
		Response resp = given().spec(specReqObj)
				       .when().get(IEndPoints.project + projectId);
		           resp.then().spec(specRespObj).log().all().statusCode(200);

//verify the project is added in database  
		boolean dbActualProjectName= dbLib.executeQueryVerifyAndGetData(
				"select project_name from project where project_id=" + "'" + projectId + "'" + ";", 1, projectName);

		Assert.assertEquals(dbActualProjectName, true);
	
	}
}
