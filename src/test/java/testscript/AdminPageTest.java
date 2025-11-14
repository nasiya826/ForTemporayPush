package testscript;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import constants.Constant;
import pages.LoginPage;
import pages.AdminUserPage;
import pages.HomePage;

public class AdminPageTest extends AppTest {
	HomePage home;
	AdminUserPage admin;
	@Test
	@Parameters({"username","password","new_UserName","new_Password"})
	public void newUser(String username,String password,String new_UserName,String new_Password) {
		LoginPage loginObj=new LoginPage(driver);
		loginObj.userNameAndPassword(username, password);
		home = loginObj.btn_signin();
		admin=home.adminMore();
		admin.adminClick()
	     .newUser(new_UserName, new_Password)
	     .newUserDropDownAndSaveBtn();
		boolean adminIsSaved=admin.isAdminSaved();
		  Assert.assertTrue(adminIsSaved,Constant.MAINERRORMESSEGE);

		/*
	 	loginObj.btn_signin();
	 
		AdminUserPage newUserObj=new AdminUserPage(driver);
		newUserObj.adminMore();
		newUserObj.adminClick();
		newUserObj.newUser(new_UserName, new_Password);
		newUserObj.newUserDropDownAndSaveBtn();
		
		*/
	}
}
