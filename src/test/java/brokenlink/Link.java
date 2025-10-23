package brokenlink;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Link {

	public static void main(String[] args) throws IOException {
			WebDriverManager.chromedriver().setup();
			WebDriver driver= new ChromeDriver();
			driver.get("https://www.flipkart.com/");
			driver.manage().window().maximize();
		List<WebElement> I=driver.findElements(By.tagName("a"));
		Iterator<WebElement> i=I.iterator();
		while(i.hasNext()) {
			WebElement W=i.next();
			String s = W.getAttribute("href");
			if(s.isEmpty() || s==null) {
				System.out.println("it is a broken link");
			}
			else
				if(!s.startsWith("https://www.flipkart.com/ "));
			{
				System.out.println("not related to link");
			}
				
					try {
						HttpURLConnection h=(HttpURLConnection) (new URL(s).openConnection());
						h.setRequestMethod("HEAD");
						h.connect();
						int ii=h.getResponseCode();
						if(ii==200) {
							System.out.println("it is not broken link" +s);
						}
							else {
								System.out.println(" broken link is " +s);
							}
					}
						catch(MalformedURLException e) {
							
							e.printStackTrace();
						}	
					}
				}

	public void Links() {
		// TODO Auto-generated method stub
		
	}
		}
	

	


