package com.hrm.ninjahrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	 WebDriver driver;
	
     @FindBy(id="username")
     private WebElement usernameTF;
     @FindBy(id="inputPassword")
     private WebElement passwordTF;
     @FindBy(xpath="//button[.='Sign in']")
     private WebElement signInnButton;
     
     public LoginPage(WebDriver driver) {
    	 this.driver=driver;
    	 PageFactory.initElements(driver, this);
     }
     
     public void loginToApp(String username,String password) {
    	 usernameTF.sendKeys(username);
    	 passwordTF.sendKeys(password);
    	 signInnButton.click();
     }
     
}
