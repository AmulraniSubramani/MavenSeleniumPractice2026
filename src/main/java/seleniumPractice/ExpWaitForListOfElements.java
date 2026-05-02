package seleniumPractice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExpWaitForListOfElements {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.get("https://www.freshworks.com/");
		By footerList = By.xpath("//ul[@class='sc-ace17a57-0 sc-63e0c791-1 kTjuIu dRHBZS']/li/a");

//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		List<WebElement> footerEleList = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(footerList));

//		List<WebElement> footerEleList = waitForElementPresence(footerList, 10);
//		System.out.println(footerEleList.size());
//
//		for (WebElement e : footerEleList) {
//			System.out.println(e.getText());
//		}

		
		printElementsTextList(footerList, 10);
	}

	public static List<WebElement> waitForElementsVisible(By footerList, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(footerList));
	}
	
	public static List<WebElement> waitForElementPresence(By footerList, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(footerList));
	}

	public static List<String> getElementsTextList(By footerList, int timeOut) {
		List<WebElement> elelist = waitForElementPresence(footerList, timeOut);
		List<String> eleValue = new ArrayList<String>();
		for (WebElement e : elelist) {
			eleValue.add(e.getText());
		}
		return eleValue;
	}

	public static void printElementsTextList(By footerList, int timeOut) {
		List<WebElement> elelist = waitForElementPresence(footerList, timeOut);
		for (WebElement e : elelist) {
			System.out.println(e.getText());
		}

	}
}
