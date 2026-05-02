package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetAttrValue {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");

		String hrefVal= driver.findElement(By.linkText("About Amazon")).getAttribute("href");
		System.out.println(hrefVal);
		String strValue =driver
		.findElement(By.xpath("//img[@alt='VIHANCO Clear Vintage Wine Glass (150ml),Embossed Retro Glass Cups for Cocktail and More,Premium Crystal Stemware...']"))
			.getAttribute("src");
		
		System.out.println(strValue);

	}

}
