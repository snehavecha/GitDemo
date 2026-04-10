package Rahulshetty;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errormessage;
	
	public void loginApplication(String email,String password )
	{
		
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		
	}
	
	public String getErrorMessage() {
		waitForWebElementToappear(errormessage);
		return errormessage.getText();
		 
		
	}
	
	public void goTo(){
	driver.get("https://rahulshettyacademy.com/client");
	
	
	}
	
}
	
	
	
	
	
	
	
	


