package com.hrm.ninjahrm.createproject;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.hrm.ninjahrm.basetest.BaseClass;
import com.hrm.ninjahrm.endpoints.IEndPoints;
import com.hrm.ninjahrm.objectrepository.DashboardPage;
import com.hrm.ninjahrm.objectrepository.ProjectPojo;

import io.restassured.response.Response;

public class CreateProject_2_Test extends BaseClass {
	@Test
	public void createProjectInBackendTest() throws EncryptedDocumentException, IOException, SQLException {
		String projectName = eLib.getDataFromExcel("Projects", 1, 0) + jLib.getRandomNumber(100);
		String createdBy = eLib.getDataFromExcel("Projects", 1, 1);
		String status = eLib.getDataFromExcel("Projects", 1, 2);
		
//create project in backend	
		ProjectPojo pObj = new ProjectPojo(projectName, status, createdBy, 0);

		Response resp = given().spec(specReqObj).body(pObj)
				       .when().post(IEndPoints.addproject);
		           resp.then().log().all();

		String projectId = resp.jsonPath().getString("projectId");

//get the data from database	
		ResultSet result = dbLib.executeSelectQuery("select * from project where project_id=" + "'" + projectId + "'" + ";");
		while (result.next())
		{
			System.out.println(result.getString(1) + "\t" + result.getString(2) + "\t" + result.getString(3) + "\t"
					+ result.getString(4) + "\t" + result.getString(5) + "\t" + result.getString(6));
		}	
		
// verify in UI
		DashboardPage dp = new DashboardPage(driver);
		dp.getProjectsLink().click();

		String actprojectName = driver.findElement(By.xpath("//tbody/tr/td[text()='" + projectName + "']")).getText();

		Assert.assertEquals(actprojectName, projectName,actprojectName + " is verified in UI");
		System.out.println(actprojectName + " is verified in UI");
	}
}
