package Rahulshetty;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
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

public class HashMapTest extends BaseTest {

	@Test(dataProvider="getData")
	public void submitOrder(HashMap<String,String> input) throws IOException {
		
		landingpage.loginApplication(input.get("email"),input.get("password"));
	
		ProductCatalog productCatalog = new ProductCatalog(driver);
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.addProductToCart(input.get("productname"));
		productCatalog.goToCartPage();
		
	}
		
		@DataProvider
		public Object[][] getData()
		{
			
			HashMap<String,String> map = new HashMap<String,String>();
			map.put("email","Ishan@gmail.com");
			map.put("password", "Welcome123*");
			map.put("productname", "ZARA COAT 3");
			
			
			HashMap<String,String> map1 = new HashMap<String,String>();
			map1.put("email","sneha678@gmail.com");
			map1.put("password", "Welcome143*");
			map1.put("productname", "ZARA COAT 3");
			
			
			return new Object[][] {{map},{map1}} ;
		}
		
}