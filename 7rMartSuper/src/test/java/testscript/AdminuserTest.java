package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constants.Constants;
import sample.AdminuserPage;
import sample.Homepage;
import sample.Loginpage;
import utilities.FakerUtility;

public class AdminuserTest extends Base{
	public Homepage home;
	public AdminuserPage admin;
	FakerUtility faker=new FakerUtility();
	
  @Test(retryAnalyzer = retry.Retry.class)//Retry
 public void enterUsernameAndPasswword() throws IOException{
	  Loginpage loginpage=new Loginpage(driver);
	  //String username=ExcelUtility .getStringData(1,0, "AdminuserPage");
	  //String password=ExcelUtility.getStringData(1, 1,"AdminuserPage");
	 loginpage.enterUsernameandPassword("admin","admin");
	   home= loginpage.clickonSigin();
	   admin=home.clickonMoreinfoAdmin();
	   admin.clickonNewbutton().enterUsernameAndPassword(faker.getFakeFirstName(),faker.getPassword()).clickonSavebutton();

		boolean admindisplayed=admin.isAlertisdisplayed();
		Assert.assertTrue(admindisplayed,Constants.ERRORMESSAGEFORADMINUSER);
	
	 /* AdminuserPage adminuser=new AdminuserPage(driver);
	 adminuser.clickonMoreinfo();
	  adminuser.clickonNewbutton();
	  adminuser.enterUsernameAndPassword("beauty", "than");
	  adminuser.enterUsertype();
	  adminuser.clickonSavebutton();*/
  }
}
