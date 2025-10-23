package brokenlink;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.By;
import java.time.Duration;

public class ChromeOptionTesting {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "\\C:\\Users\\USER\\eclipse-workspace\\brokenlink\\src\\test\\resources\\Drive\\chromedriver.exe");
		ChromeOptions opt = new ChromeOptions();
		
	    opt.addArguments("start-maximized");
	    opt.addArguments("--disable-notifications");
	    opt.addArguments("--disable-popup-blocking"); 
	    WebDriver driver = new ChromeDriver();
		driver.get("https://google.com/maps");
		driver.manage().timeouts().implicitlyWait(Duration .ofSeconds(20));
		driver.findElement(By.xpath("//input[@class='fontBodyMedium searchboxinput xiQnY '] ")).sendKeys("tambaram");
		driver.findElement(By.xpath("(//span[text()='Tambaram'])[1]")).click();
		driver.findElement(By.xpath("//div[text()='Directions']")).click();
		

	}
}


