package pagetestutility;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import baselibrary.BaseLibrary;
import pageutility.Register_User;

public class Register_User_Test extends BaseLibrary
{

	Register_User obj;
	@BeforeTest(groups= {"smoke","sanity","regression"})
	@Parameters("browserName")
	public void launchUrl(String browserName)
	{
		launchurl(browserName);
		obj = new Register_User();
	}
	@Test(priority=1, groups= {"smoke","regression"})
	public void Home_page_visible()
	{
		obj.Home_page_visible();
	}
	@Test(priority=2, groups= {"smoke","regression"})
	public void Click_On_register_Btn()
	{
		obj.Click_On_register_Btn();
	}
	@Test(priority=3, groups= {"smoke","regression"})
	public void Check_User_signupVisible()
	{
		obj.Check_User_signupVisible();
	}
	@Test(priority=4, groups= {"smoke","regression"})
	public void sendDetails()
	{
		obj.sendDetails();
	}
	
	
}
