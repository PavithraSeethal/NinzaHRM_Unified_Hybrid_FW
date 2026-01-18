package com.hrm.ninjahrm.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	WebDriver driver;
	 
	 public HomePage(WebDriver driver) {
   	 this.driver=driver;
   	 PageFactory.initElements(driver, this);
    }
	 
	 @FindBy(xpath ="//div[@class='user-icon']/*[local-name()='svg']")
     private WebElement logoutIcon;
	 
	 public void getlogoutIcon() {
			logoutIcon.click();
		}
	 
	 
}
