package rahulshettyacademy.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractComponent {
	
	WebDriver driver;

	public AbstractComponent(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;

	public void waitForElementToAppear(By findBy) {
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	
	}
	
	public void waitForElementToDisappear(WebElement ele)  {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
 wait.until(ExpectedConditions.invisibilityOf(ele));	
		
	}
	
	
public void waitForWebElementToappear(WebElement ele1)  {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
 wait.until(ExpectedConditions.visibilityOf(ele1));	
		
	}
	
		
	public void goToCartPage() {
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[routerlink*='cart']")));
		//element.click();
		
		cartHeader.click();
		
	}
	
	
}
