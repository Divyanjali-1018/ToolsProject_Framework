package PracticeTests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
//import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import POMPackage.CartPage;
import POMPackage.HomePage;
import POMPackage.ProductPage;
import WebDriverUtility.WebDriverUtility;

public class FindingHammerTest {
	WebDriver driver;
	@BeforeMethod(alwaysRun = true)
	public void launch() {
		String browser = System.getProperty("browser", "chrome"); // default if -Dbrowser isn't passed
		WebDriverUtility wu=new WebDriverUtility();
		wu = new WebDriverUtility();
		driver = wu.launchBrowser(browser);
		driver.get("https://practicesoftwaretesting.com/");
		wu.maximizeScreen(driver);
		wu.implicitlyWait(driver);
	}
	
	@Test
	public void findExpensiveHammer() {
//		String browser=System.getProperty("browser");
		WebDriverUtility wu=new WebDriverUtility();
//		driver=wu.launchBrowser(browser);
//		driver.get("https://practicesoftwaretesting.com/");
//		wu.maximizeScreen(driver);
//		wu.implicitlyWait(driver);
	
		HomePage hp=new HomePage(driver);
		wu.explicitlyWaitForVisibilityOfElement(driver, hp.getCheckboxHammer());
		hp.getCheckboxHammer().click();
		
//		wu.explicitlyWaitForPresenceOfElement(driver, driver.findElement(By.cssSelector("[data-test='filter_completed']")));
		WebElement price=hp.getPriceDropdown();
		wu.explicitlyWaitForClickabilityOfElement(driver, price);
		Select sel=new Select(price);
		sel.selectByValue("price,desc");
		
		wu.explicitlyWaitForVisibilityOfElement(driver, hp.getNameOfFirstProd());
		String ProdName=hp.getNameOfFirstProd().getText();
		wu.explicitlyWaitForVisibilityOfElement(driver, hp.getPriceOfFirstProd());
		String ProdPrice=hp.getPriceOfFirstProd().getText();
		
		hp.ClickFirstProd();
		ProductPage pp=new ProductPage(driver);
		wu.explicitlyWaitForVisibilityOfElement(driver, pp.getIncreaseQuantityBtn());
		pp.ClickOnIncreaseQuantityBtn();
		pp.ClickOnAddToCartBtn();
		
		wu.explicitlyWaitForInvisibilityOfElement(driver, driver.findElement(By.xpath("//div[@class='ng-tns-c969959638-0 toast-message ng-star-inserted']")));
		wu.explicitlyWaitForClickabilityOfElement(driver, pp.getCartBtn());
		pp.ClickOnCartBtn();
		CartPage cp=new CartPage(driver);
		
		wu.explicitlyWaitForVisibilityOfElement(driver, cp.getProdNameInCart());
		String actName=cp.getProductName();
		String actPrice=cp.getProductPrice();
		String TotalPrice=cp.getTotalPrice();
		
		Assert.assertEquals(actName.stripTrailing(), ProdName,"Names not matching");
		Assert.assertEquals(actPrice, ProdPrice,"Prices not matching");
		
		float priceInt=Float.parseFloat(ProdPrice.replace("$","").trim());
		float totalPriceInt=Float.parseFloat(TotalPrice.replace("$", "").trim());
		
		Assert.assertEquals(totalPriceInt, priceInt*2,"the total not equals price × 2");
		System.out.println("Product price = "+ProdPrice);
		System.out.println("Total price = "+TotalPrice);
//		
//		driver.quit();
	}
	
	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}

}
