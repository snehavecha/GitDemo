package Rahulshetty;

import org.testng.Assert;
import org.testng.annotations.Test;

import Rahulshetty.TestComponents.BaseTest;

public class ErrorValidation extends BaseTest{
	
	@Test
	
	public void submitOrder() {
		
		landingpage.loginApplication("Ishan@gmail.com", "elcome123*");
		Assert.assertEquals(landingpage.getErrorMessage(),"Incorrect email or password.");
		
		
	}
	
	

}
