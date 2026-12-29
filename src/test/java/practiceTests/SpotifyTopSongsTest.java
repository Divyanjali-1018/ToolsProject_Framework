package practiceTests;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class SpotifyTopSongsTest {

	WebDriver driver;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	@Test
	public void printTopSongs() throws IOException, InterruptedException {
		Workbook wb = new XSSFWorkbook();
		Sheet sh = wb.createSheet("songs");

		String[] artists = { "Arijit Singh", "Taylor Swift" };
		int rowNum = 0;

		for (String artist : artists) {
			driver.get("https://open.spotify.com/search/" + artist.replace(" ", "%20") + "/artists");
			driver.findElement(By.cssSelector("main a[href^='/artist/']")).click();
			Thread.sleep(5000);

			List<WebElement> songs = driver.findElements(
					By.cssSelector("main a[data-testid='internal-track-link']"));
			Assert.assertTrue(songs.size() >= 5, "Fewer than 5 songs found for " + artist);

			for (int i = 0; i < 5; i++) {
				Row row = sh.createRow(rowNum++);
				row.createCell(0).setCellValue(artist);
				row.createCell(1).setCellValue(songs.get(i).getText());
			}
		}

		try (FileOutputStream fos = new FileOutputStream("SpotifyTopSongs.xlsx")) {
			wb.write(fos);
		}
		wb.close();
	}

	@AfterClass(alwaysRun = true)
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}