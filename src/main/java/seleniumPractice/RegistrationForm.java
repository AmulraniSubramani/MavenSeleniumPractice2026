package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationForm {

	public static void main(String[] args) {

		BrowserUtil br = new BrowserUtil();
		WebDriver driver = br.initDriver("chrome");
		br.launchUrl("https://naveenautomationlabs.com/opencart/index.php?route=account/login");
		
		System.out.println(br.getTitle());
		
		//locators
		
		By register= By.linkText("Register");
		By firstName = By.id("input-firstname");
		By lastName = By.id("input-lastname");
		By emailID= By.id("input-email");
		By telePhone = By.id("input-telephone");
		By password= By.id("input-password");
		By pConfirm= By.id("input-confirm");
			
		
		ElementUtil ele= new ElementUtil(driver);
		ele.doClick(register);
		
		// fill the form
		System.out.println(br.getTitle());
		ele.doSendKey(firstName, "Amulrani");
		ele.doSendKey(lastName, "subramani");
		ele.doSendKey(emailID, "subramani@gmail.com");
		ele.doSendKey(telePhone, "4586945");
		ele.doSendKey(password, "Amulrani2026@123");
		ele.doSendKey(pConfirm, "Amulrani2026@123");
		System.out.println(br.getTitle());
		br.closeBrowser();
		

	}

}
