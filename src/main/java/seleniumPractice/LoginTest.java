package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginTest {

	public static void main(String[] args) {
		
		BrowserUtil  br= new BrowserUtil();
		WebDriver driver =	br.initDriver("chrome");
		
		br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		System.out.println(br.getTitle());
		
		By emailId=By.name("email");
		By passWd=By.name("password");
		
		ElementUtil eleItil = new ElementUtil(driver);
		
		eleItil.doSendKey(emailId, "anulekhasri27@gmail.com");
		eleItil.doSendKey(passWd, "Amulrani@123");
		
		br.closeBrowser();

	}

}
