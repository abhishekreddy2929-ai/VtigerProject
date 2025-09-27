package Vtiger.organization;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.ActiTimeGenericpackage.FileUtils;
import com.crm.Vtiger.GenericLibrary.JavaUtility;
import com.crm.Vtiger.POM.Homepage;
import com.crm.Vtiger.POM.organization;

public class Createorganization {
	@Test
	public void createOrg(WebDriver driver) throws EncryptedDocumentException, IOException {
		Homepage hp=new Homepage(driver);
		hp.clickOnOrganization(driver);
		FileUtils f=new FileUtils();
		JavaUtility jutil=new JavaUtility();
		int ran=jutil.getrandom(25);
		organization op=new organization(driver);
		String name=f.readDataFromExcel("Sheet1", 1, 1);
		op.createOrg(driver, name+ran, "Engineering");
	}
	@Test
	public void intentionalfail() {
		Assert.fail();
	}
}
