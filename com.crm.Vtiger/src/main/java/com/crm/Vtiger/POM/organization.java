package com.crm.Vtiger.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.Vtiger.GenericLibrary.SeleniumUtility1;

public class organization {
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement plusion;
	
	@FindBy(name="accountname")
	private WebElement orgname;
	
	@FindBy(name="industry")
	private WebElement industryaddress;
	
	@FindBy(name="accounttype")
	private WebElement typeaddress;
	
	@FindBy(name="assigntype")
	private WebElement typeassign;
	
	@FindBy(name="button")
	private WebElement savebutton;
	
	
	//intialization
	

	public WebElement getPlusion() {
		return plusion;
	}


	public WebElement getOrgname() {
		return orgname;
	}


	public WebElement getIndustryaddress() {
		return industryaddress;
	}

	public WebElement getTypeaddress() {
		return typeaddress;
	}

	
	public WebElement getAssignedTo() {
		return typeassign;
	}

	public WebElement getSavebtn() {
		return savebutton;
	}
	public organization(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void createOrg(WebDriver driver,String name,String value) {
		organization op=new organization(driver);
		op.getPlusion().click();
		op.getOrgname().sendKeys(name);
		WebElement address1=op.getIndustryaddress();
		SeleniumUtility1 s= new SeleniumUtility1();
		s.selectOptionByValue(address1,value);
	}
}
