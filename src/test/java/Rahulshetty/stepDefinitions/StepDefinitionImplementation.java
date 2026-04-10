package Rahulshetty.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Rahulshetty.LandingPage;
import Rahulshetty.ProductCatalog;
import Rahulshetty.TestComponents.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImplementation extends BaseTest{
	public LandingPage landingpage;
	ProductCatalog productCatalog;
	@Given("I landed on page")
	public void I_landed_on_page() throws IOException {
		
		landingpage = launchApplication();
		
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_password(String username, String password){
		
		landingpage.loginApplication(username,password);
		
	}
	
	@When("^I add product (.+) to cart$")
	public void I_add_Product_to_Cart(String productName) {
	    productCatalog = new ProductCatalog(driver);
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.addProductToCart(productName);
		
		driver.close();
		
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_And_Submit() {
		productCatalog.goToCartPage();
		
		
	}
	
	@Then("\"Thankyou for the order.\" message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmation_page() {
	    throw new io.cucumber.java.PendingException();
	}
	
	

	// Then "Incorrect email or password." message is displayed on confirmationPage
	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmation_page(String str) {
		Assert.assertEquals(landingpage.getErrorMessage(),str);
		driver.close();
	}
	
	
	
}
