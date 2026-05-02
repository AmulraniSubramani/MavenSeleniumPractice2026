package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleAttribute {

	public static void main(String[] args) {
	
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://orangehrm.com/en/book-a-free-demo");
		
		BrowserUtil br= new BrowserUtil();
		String attrValue= br.doGetElement(By.id("Form_getForm_FullName")).getAttribute("type");
		System.out.println(attrValue);
		if(attrValue.equals("type")) {
			System.out.println("element is text");
		}

	}

}
