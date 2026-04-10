package Rahulshetty;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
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

public class JsonFileTest extends BaseTest {

	@Test(dataProvider="getData")
	public void submitOrder(HashMap<String,String> input) throws IOException {
		
		landingpage.loginApplication(input.get("email"),input.get("password"));
	
		ProductCatalog productCatalog = new ProductCatalog(driver);
		List<WebElement> products = productCatalog.getProductList();
		productCatalog.addProductToCart(input.get("productname"));
		productCatalog.goToCartPage();
		
	}

	
		
		@DataProvider
		public Object[][] getData() throws IOException 

		{
		
			List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\Rahulshetty\\data\\PurchaseOrder.json");

			return new Object[][] {{data.get(0)},{data.get(1)}} ;
		}
		
}