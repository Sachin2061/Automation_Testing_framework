package pageutility;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrary.BaseLibrary;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Register_User extends BaseLibrary
{
	public Register_User() 
	{
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[@href='/login']")
	private WebElement Register_User_Btn;
	@FindBy(xpath="//div[@class='header-middle']")
	private WebElement Home_page_visible;
	@FindBy(xpath="//h2[text()='New User Signup!']")
	private WebElement Check_User_signupVisible;
	@FindBy(xpath="//input[@data-qa='signup-name']")
	private WebElement Send_Name;
	@FindBy(xpath="//input[@data-qa='signup-email']")
	private WebElement Send_email;
	@FindBy(xpath="//button[@data-qa='signup-button']")
	private WebElement ClickOnSignupBtn;
	@FindBy(xpath="//b[text()='Enter Account Information']")
	private WebElement Check_Test_Visible;
	@FindBy(xpath="//input[@id='id_gender1']")
	private WebElement ClickOnTitleBtn;
	@FindBy(xpath="//input[@type='password']")
	private WebElement ClickOnPasswordbtn;
	public void Home_page_visible()
	{
		if(Home_page_visible.isDisplayed())
		{
			System.out.println("Yes. Home page is visible");
		}
		else
		{
			System.out.println("No. Home page is Not visible");
		}
	}
	public void Click_On_register_Btn()
	{
		Register_User_Btn.click();
	}
	public void Check_User_signupVisible()
	{
		if(Check_User_signupVisible.isDisplayed())
		{
			System.out.println("Yes. Signup Btn is visible");
		}
		else
		{
			System.out.println("No. Signup Btn is Not visible");
		}
	}
	public void sendDetails()
	{
		Send_Name.sendKeys("sachin");
		Send_email.sendKeys("sachin1245@gmail.com");
		ClickOnSignupBtn.click();
	}
//	Verify that 'ENTER ACCOUNT INFORMATION' is visible
	public void Check_Test_Visible()
	{
		if(Check_Test_Visible.isDisplayed())
		{
			System.out.println("Yes. Signup Btn is visible");
		}
		else
		{
			System.out.println("No. Signup Btn is Not visible");
		}
	}
	public void fillDetails()
	{
		ClickOnTitleBtn.click();
		ClickOnPasswordbtn.sendKeys("sachin@123");
	}
	public void edOFtask()
	{
		System.out.println("autoatin done");
	}
	
	
	
	
		
	
}
