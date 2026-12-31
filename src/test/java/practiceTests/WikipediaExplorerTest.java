package practiceTests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WikipediaExplorerTest {

	@Test
	public void searchBengaluruAndVerify() throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.wikipedia.org/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id("js-lang-list-button")).click();
		driver.findElement(By.xpath("//div[@class='langlist langlist-large hlist']//a[@lang='en' and contains(@href,'//en')]")).click();
		
//		Actions action=new Actions(driver);
//		action.sendKeys(, "Bengaluru");
		driver.findElement(By.xpath("//input[@id='searchInput']")).sendKeys("Bengaluru");
		driver.findElement(By.xpath("//form[@id='searchform']//button[.='Search']")).click();
		
		String title = driver.findElement(By.xpath("//h1[@id='firstHeading']//span[@class='mw-page-title-main']")).getText();
		
		Assert.assertEquals(title, "Bengaluru");
		
		List<WebElement> h2s=driver.findElements(By.tagName("h2"));
		System.out.println(h2s.size());
		
		for(WebElement h2:h2s) {
			System.out.println(h2.getText());
		}
		
		WebElement references=driver.findElement(By.xpath("//div[@class='mw-heading mw-heading2']//h2[.='References']"));
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", references);

		TakesScreenshot ts= (TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("./ss/ref.png"));
		
		driver.quit();
	}
}
