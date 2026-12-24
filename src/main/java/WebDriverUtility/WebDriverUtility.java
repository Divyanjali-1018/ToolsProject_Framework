package WebDriverUtility;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	public WebDriver launchBrowser(String browser) {
		if(browser.equals("Chrome")) {
			driver=new ChromeDriver();
		}else if(browser.equals("Edge")) {
			driver=new EdgeDriver();
		}else if(browser.equals("Firefox")) {
			driver=new FirefoxDriver();
		}else {
			driver=new ChromeDriver();
		}
		return driver;
	}
	
	public void maximizeScreen(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	public void implicitlyWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void explicitlyWaitForVisibilityOfElement(WebDriver driver,WebElement ele) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele));	
	}
	
	public void explicitlyWaitForPresenceOfElement(WebDriver driver, WebElement ele) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20)) ;
		wait.until(ExpectedConditions.presenceOfElementLocated((By) ele));
	}
	
	public void explicitlyWaitForClickabilityOfElement(WebDriver driver,WebElement ele) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	
	public void explicitlyWaitForInvisibilityOfElement(WebDriver driver,WebElement ele) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(25));
		wait.until(ExpectedConditions.invisibilityOf(ele));	
	}
}
