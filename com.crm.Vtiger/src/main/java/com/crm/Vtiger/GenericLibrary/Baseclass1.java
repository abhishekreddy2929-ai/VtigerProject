package com.crm.Vtiger.GenericLibrary;

import java.io.IOException;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.ActiTimeGenericpackage.FileUtils;
import com.crm.Vtiger.POM.Homepage;
import com.crm.Vtiger.POM.Loginpage;

public class Baseclass1 {
	public static WebDriver driver;
	public FileUtils f=new FileUtils();
	SeleniumUtility1 sutil=new SeleniumUtility1();

	@BeforeSuite
	public void Connectdatabase() {
		Reporter.log("database is connected",true);
		
	}
	@BeforeTest
	public void LaunchBrowser() throws IOException {
		driver=new ChromeDriver();
		sutil.maximizeBrowser(driver);
		sutil.implicitWait(driver);
		String url=f.readDataFromProperty("url");
	    driver.get(url);
		Reporter.log("browser launched",true);
	}
	@BeforeMethod
	public void LogintoVtiger() throws IOException {
		Loginpage lp=new Loginpage(driver);
		String un=f.readDataFromProperty("username");
		String pw=f.readDataFromProperty("password");
		lp.login(driver, un, pw);
		lp.getlgbtn().click();
		Reporter.log("login",true);
	}
	
	@AfterMethod
	public void logoutfromvtiger() {
		Homepage hp =new Homepage(driver);
//		WebElement element=hp.getimgaddress();
//		Actions a =new  Actions(d);
//		a.moveToElement(element).perform();
//		hp.getsignout().click();
		hp.home(driver);
		Reporter.log("logout in sucessfully",true);		
	
	}
	@AfterTest
	public void closeBrowser()
	{
		sutil.browserClosing(driver);
		Reporter.log("Browser Closed",true);
	}
	@AfterSuite
	public void databaseDisconnect() {
		Reporter.log("DataBase Disconnected",true);
	}


}


