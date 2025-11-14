package testscript;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import constants.Constant;
import pages.HomePage;
import pages.LoginPage;
public class LoginPageTest extends AppTest{
	HomePage home;//globally declaire
  @Test
  public void loginPage() {
	  LoginPage login= new LoginPage(driver);
	  login.userNameAndPassword("admin","admin");
	  home=login.btn_signin();
	  boolean dashboardDisplayed=login.isDashboardDisplayed();
	  Assert.assertTrue(dashboardDisplayed,Constant.ERRORMESSEGE);
  }                      //true,             false message from Constant class
  
	  @Test
	  @Parameters({"username","password"})
	  public void invalidUsernameAndValidPassword(String username,String password){
		 LoginPage login=new LoginPage(driver);
		 login.userNameAndPassword(username,password);
		 login.btn_signin();
		 
	  }
	  @Test(dataProvider = "Credentials")
	  public void invalidUsernameAndPassword(String username,String password) {
		  LoginPage login=new LoginPage(driver);
			 login.userNameAndPassword(username,password);
			 login.btn_signin(); 
	  }
	  @DataProvider(name="Credentials")
	  public Object[][] testData(){
		  Object data[][]= {{"Nasiya","2004"},{"Jimin","1995"}};
		  
		return data;
		  
	  }
	  
}
