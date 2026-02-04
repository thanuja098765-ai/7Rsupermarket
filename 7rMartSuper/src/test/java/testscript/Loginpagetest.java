package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constants.Constants;
import sample.Homepage;
import sample.Loginpage;

public class Loginpagetest extends Base {
public Homepage home;	

 
@Test(groups ="smoke",description="verifyusernameandpassword")
  public void enterCorrectUsernameAndCorrectPassword() throws IOException {
	  Loginpage loginpage=new Loginpage(driver);
	 // String username=ExcelUtility.getStringData(1, 0,"Loginpage");
	  //String password=ExcelUtility.getStringData(1, 1,"Loginpage");
	  loginpage.enterUsernameandPassword("admin","admin");
	home=loginpage.clickonSigin();
	  boolean dashboarddisplayed=loginpage.isDashboardisdisplayed();
	  Assert.assertTrue(dashboarddisplayed,Constants.ERRORMESSAGEFORLOGIN);
	  }
  @Test(groups ="smoke")
  public void enterCorrectUsernameAndWrongPassword() throws IOException {
	  Loginpage loginpage=new Loginpage(driver);
	 // String username=ExcelUtility.getStringData(2, 0, "Loginpage");
	  //String password=ExcelUtility.getStringData(2, 1, "Loginpage");
	 loginpage.enterUsernameandPassword("admin","1234");
	 home= loginpage.clickonSigin();
	 boolean dashboarddisplayed=loginpage.isDashboardisdisplayed1();
	  Assert.assertTrue(dashboarddisplayed,Constants.ERRORMESSAGEFORLOGIN1);
	  
	  }
  @Test(dataProvider = "cerenditials")
  public void enterWrongUsernameAndCorrectPassword(String Username,String Password) {
	  Loginpage loginpage=new Loginpage(driver); 
	  loginpage.enterUsernameandPassword(Username,Password);
	 home= loginpage.clickonSigin();
	 boolean dashboarddisplayed=loginpage.isDashboardisdisplayed2();
	  Assert.assertTrue(dashboarddisplayed,Constants.ERRORMESSAGEFORLOGIN2);
	  
	  }
  @Test
  public void enterWrongUsernameAndWrongPassword() throws IOException {
	  Loginpage loginpage=new Loginpage(driver);
	  //String username=ExcelUtility.getStringData(3, 0,"Loginpage");
	  //String password=ExcelUtility.getStringData(3, 1,"Loginpage");
	  loginpage.enterUsernameandPassword("admin","admin");
	  loginpage.clickonSigin();
	  boolean dashboarddisplayed=loginpage.isDashboardisdisplayed3();
	  Assert.assertTrue(dashboarddisplayed,Constants.ERRORMESSAGEFORLOGIN3);
	  

	  }
  @DataProvider(name="cerenditials")
  public Object[][] data(){
	  Object testdata[][]= {{"admin","1q3w4r"},{"admin","admi"}};
	  return testdata;
  }
  
}