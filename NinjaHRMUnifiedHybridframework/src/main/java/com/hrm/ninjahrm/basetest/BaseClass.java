package com.hrm.ninjahrm.basetest;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.hrm.ninjahrm.dbutility.DBUtility;
import com.hrm.ninjahrm.fileutility.ExcelUtility;
import com.hrm.ninjahrm.fileutility.FileUtility;
import com.hrm.ninjahrm.objectrepository.HomePage;
import com.hrm.ninjahrm.objectrepository.LoginPage;
import com.hrm.ninjahrm.webdriverutility.JavaUtility;
import com.hrm.ninjahrm.webdriverutility.WebdriverUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseClass {

	public String BROWSER;
	public String URL;
	public String USERNAME;
	public String PASSWORD;
	public WebDriver driver = null;

	public FileUtility fLib = new FileUtility();
	public ExcelUtility eLib = new ExcelUtility();
	public WebdriverUtility wLib = new WebdriverUtility();
	public JavaUtility jLib = new JavaUtility();
	public DBUtility dbLib=new DBUtility();
	

	public static RequestSpecification specReqObj;
	public static ResponseSpecification specRespObj;

	@BeforeSuite
	public void configBS() throws Throwable

	{

		dbLib.getDbConnection();
        System.out.println("===========Connected to Database============");
        
        RequestSpecBuilder reqBuilder = new RequestSpecBuilder();
        reqBuilder.setContentType(ContentType.JSON);
        reqBuilder.setBaseUri(fLib.getDataFromPropertiesFile("BaseUrl"));
		specReqObj = reqBuilder.build();
		
		ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specRespObj = resBuilder.build();

	}

	@BeforeClass
	public void launchBrowser() throws IOException {
		// BROWSER = browser;
		BROWSER = fLib.getDataFromPropertiesFile("browser");
		URL = fLib.getDataFromPropertiesFile("url");

		ChromeOptions option = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("profile.password_manager_leak_detection", false);
		option.setExperimentalOption("prefs", prefs);

		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver(option);
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new ChromeDriver();
		}

		wLib.maximizeWindow(driver);
		wLib.waitForPageTOLoad(driver);
		driver.get(URL);

	}

	@BeforeMethod
	public void loginToApp() throws IOException {
		USERNAME = fLib.getDataFromPropertiesFile("username");
		PASSWORD = fLib.getDataFromPropertiesFile("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApp(USERNAME, PASSWORD);
	}

	@AfterMethod
	public void logoutBrowser() throws InterruptedException {
		Thread.sleep(6000);
		HomePage hp = new HomePage(driver);
		hp.getlogoutIcon();
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}

}
