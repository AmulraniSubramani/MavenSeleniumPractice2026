package seleniumPractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HeaderLink {

	static WebDriver driver;
	
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver=new ChromeDriver();
		
		driver.get("https://classic.freecrm.com/");
		
		//to get headers link
//		By headerXpath= By.xpath("//div[@id='navbar-collapse']/ul/li");
//		
//		List<WebElement> headerList= driver.findElements(headerXpath);
//		
//		System.out.println(headerList.size());
//		
//		for(WebElement e: headerList) {
//		String headerName=e.getText();
//		if(headerName.equals("Pricing")) {
//			e.click();
//			break;
//		}
//					
//		}
		
		// to get only footer link name
		
		By sectionHeader=By.xpath("//div[@class='col-sm-10']/h3");
		List<WebElement> footerLink= driver.findElements(sectionHeader);
		System.out.println(footerLink.size());
		
		for(WebElement e: footerLink) {
			String footerLinkText= e.getText();
			System.out.println("Footer Link Text is : " + footerLinkText);
		}
	}

}
