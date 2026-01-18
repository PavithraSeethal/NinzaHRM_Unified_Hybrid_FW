package com.hrm.ninjahrm.createproject;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.ninjahrm.basetest.BaseClass;
import com.hrm.ninjahrm.endpoints.IEndPoints;
import com.hrm.ninjahrm.objectrepository.DashboardPage;
import com.hrm.ninjahrm.objectrepository.ProjectPojo;
import com.hrm.ninjahrm.objectrepository.ProjectsPage;

import static io.restassured.RestAssured.*;

public class CreateProject_3_Test extends BaseClass {
	@Test
	public void createProjectInDBTest() throws EncryptedDocumentException, IOException {
		String projectId = eLib.getDataFromExcel("Project_DB", 1, 0) + jLib.getRandomNumber(1000);
		String createdBy = eLib.getDataFromExcel("Project_DB", 1, 1);
		String projectName = eLib.getDataFromExcel("Project_DB", 1, 2) + jLib.getRandomNumber(1000);
		String status = eLib.getDataFromExcel("Project_DB", 1, 3);
		String updatedProjectName = eLib.getDataFromExcel("Project_DB", 1, 4) + jLib.getRandomNumber(1000);

//create project in DB
		int num = dbLib.executeUpdateQuery(
				"insert into project (project_id,created_by,created_on,project_name,status,team_size)\r\n" + "values('"
						+ projectId + "','" + createdBy + "','07/01/2026','" + projectName + "','" + status + "',0);");

		Assert.assertEquals(num, 1, projectId + " is not created in database");
		System.out.println(projectId + " is created in database");
		
//update project in backend
		ProjectPojo pObj = new ProjectPojo(updatedProjectName, status, createdBy, 0);

		given().spec(specReqObj).body(pObj)
		.when().put(IEndPoints.project + projectId)
		.then().log().all()
			   .statusCode(200);

//delete the project in frontend	
       DashboardPage dp=new DashboardPage(driver);
       ProjectsPage pp=new ProjectsPage(driver, wLib);
       
       dp.getProjectsLink().click();
		
	   driver.findElement(By.xpath("//tbody/tr/td[text()='"+updatedProjectName+"']/following-sibling::td/a[@class='delete']")).click();
	   pp.getDeleteButton().click();
	   System.out.println(updatedProjectName+" is deleted successfully");
		
	}

}
