package Rahulshetty;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rahulshetty.TestComponents.BaseTest;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	@Test(dataProvider="getData")
	public void submitOrder(String email, String password, String productname) throws IOException {
		
		
	
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		
		landingpage.loginApplication(email,password);
	
		ProductCatalog productCatalog = new ProductCatalog(driver);
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.addProductToCart(productname);
		productCatalog.goToCartPage();
		
	}
			
		
		@DataProvider
		public Object[][] getData()
		{
			return new Object[][] {{"Ishan@gmail.com","Welcome123*","ZARA COAT 3",},{"sneha678@gmail.com","Welcome143*","ZARA COAT 3"}} ;
		}
		
		

/*	List<WebElement> cartproducts =	driver.findElements(By.cssSelector(".cartSection h3"));
		
	boolean match = cartproducts.stream().anyMatch(cartpro->cartpro.getText().equalsIgnoreCase(productname));
	Assert.assertTrue(match);
	
	driver.findElement(By.cssSelector(".totalRow button")).click();

	Actions a = new Actions(driver);
	a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "india").build().perform();
	
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	
	driver.findElement(By.cssSelector(".ta-results button:nth-of-type(2)")).click();
	
	driver.findElement(By.cssSelector(".action__submit")).click();*/
	

	

}
