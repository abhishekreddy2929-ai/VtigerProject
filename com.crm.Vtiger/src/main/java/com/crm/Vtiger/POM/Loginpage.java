package com.crm.Vtiger.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class Loginpage {
	
	//declaration
	@FindBy(name="user_name")
	private WebElement untbx;
	
	@FindBy(name="user_password")
	private WebElement pwtbx;
	
	@FindBy(id="submitButton")
	private WebElement lgbtn;
	
//intialization
	public Loginpage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	

//ulilization
	public WebElement getuntbx() {
		return untbx;	
	}
	public WebElement getpwtbx() {
		return pwtbx;
}
	public WebElement getlgbtn() {
		return lgbtn;
	}

//business logic
public void login(WebDriver driver,String username,String password) {
	Loginpage lp=new Loginpage(driver);
	 lp.getuntbx().sendKeys(username);
	 lp.getpwtbx().sendKeys(password);
	 //lp.getlgbtn().click();
}
}
