package seleniumPractice;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TotalImages {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		List<WebElement> imagesList = driver.findElements(By.tagName("img"));
//		
//		System.out.println("Images List :" + imagesList.size());
//		
////		for (WebElement e:imagesList) {
////			e.getText();
////		}
//		
//		for(int a=0; a<imagesList.size();a++ ) {
//			String altValue = imagesList.get(a).getAttribute("alt");
//			String srcValue = imagesList.get(a).getAttribute("src");
//			System.out.println(altValue + " :"  + srcValue);
//		}

		
		// total link in the page
		
		List<WebElement> totalLink=  driver.findElements(By.tagName("a"));
		
		System.out.println("Total link: " + totalLink.size());
		for(WebElement e: totalLink) {
			String hrefValue=  e.getAttribute("href");
			String hrefText = e.getText();
			System.out.println("HrefValue : " + hrefValue + "Text:  " + hrefText);
		}
		
	}

}
