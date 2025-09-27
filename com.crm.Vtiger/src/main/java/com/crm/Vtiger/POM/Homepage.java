package com.crm.Vtiger.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.crm.Vtiger.GenericLibrary.SeleniumUtility1;

public class Homepage {
	//declaration
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement imgaddress;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;
	
	
	@FindBy(linkText = "Organizations")
	private WebElement orgelement;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactelement;
	
	@FindBy(linkText = "Opportunities")
	private WebElement opportunitieselement;
	
//	intialization
	public Homepage (WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public WebElement getImgaddress() {
		return imgaddress;
	}
	public WebElement getSignout() {
		return signout;
	}
	public WebElement getOrgelement() {
		return orgelement;
	}
	public WebElement getContactelement() {
		return contactelement;
	}
	public WebElement getOpportunitieselement() {
		return opportunitieselement;
	}
	public WebElement getimgaddress() {
		return imgaddress;
		
	}
	public WebElement getsignout() {
		return signout;
	}
	//businesslogic
	public void home(WebDriver driver) {
		Homepage hp=new Homepage(driver);
		WebElement element = hp.getimgaddress();
		/*Actions a=new Actions(driver);
		  a.moveToElement(element).perform();*/
		SeleniumUtility1 s=new SeleniumUtility1();
		//s.mouseHover(driver, element);
		s.mouseHover(driver, element);
		hp.getsignout().click();
	}
	public void closeBrowser(WebDriver driver) {
		driver.quit();
	}
	public void clickOnOrganization(WebDriver driver) {
		Homepage hp=new Homepage(driver);
		hp.getOrgelement().click();
	}
}
