package com.hrm.ninjahrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hrm.ninjahrm.webdriverutility.WebdriverUtility;

public class ProjectsPage {
	WebDriver driver;
	WebdriverUtility wLib;

	public ProjectsPage(WebDriver driver,WebdriverUtility wLib) {
		this.wLib=wLib;
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Create Project']")
	private WebElement createProjectButton;
	@FindBy(name = "projectName")
	private WebElement projectNameTF;
	@FindBy(name = "createdBy")
	private WebElement createdByTF;
	@FindBy(xpath = "//label[.='Project Status* ']/parent::div/select[@name='status']")
	private WebElement statusDropDown;
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement addProjectButton;
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement deleteButton;
	
	
	public void createProject(String projectName,String createdBy, String text)
	{
		createProjectButton.click();
		projectNameTF.sendKeys(projectName);
		createdByTF.sendKeys(createdBy);
		wLib.selectByVisibleText(statusDropDown, text);
		addProjectButton.click();			
	}
	
	
	public WebElement getCreateProjectButton() {
		return createProjectButton;
	}


	public void setCreateProjectButton(WebElement createProjectButton) {
		this.createProjectButton = createProjectButton;
	}


	public WebElement getProjectNameTF() {
		return projectNameTF;
	}


	public void setProjectNameTF(WebElement projectNameTF) {
		this.projectNameTF = projectNameTF;
	}


	public WebElement getCreatedByTF() {
		return createdByTF;
	}


	public void setCreatedByTF(WebElement createdByTF) {
		this.createdByTF = createdByTF;
	}


	public WebElement getStatusDropDown() {
		return statusDropDown;
	}


	public void setStatusDropDown(WebElement statusDropDown) {
		this.statusDropDown = statusDropDown;
	}


	public WebElement getDeleteButton() {
		return deleteButton;
	}

	
	public void setDeleteButton(WebElement deleteButton) {
		this.deleteButton = deleteButton;
	}

	
}
