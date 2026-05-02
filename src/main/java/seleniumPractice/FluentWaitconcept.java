package seleniumPractice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FluentWaitconcept {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.freshworks.com/");
		By product = By.xpath("//span[contains(text(),'Productss')]");

		// Wait<WebDriver> wait= new FluentWait(<WebDriver>driver);

		waitForElementPrsentWithFluentWait(product, 10, 2000);

	}
	
	public static WebElement waitForElementPrsentWithWebDriverWait(By locator, int timeOut, int pollingTime) {
		WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		wait.withMessage(Error.TIME_OUT_WEB_ELEMENT_MSG)		
				.pollingEvery(Duration.ofMillis(pollingTime))
						.ignoring(StaleElementReferenceException.class, ElementNotInteractableException.class);
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}


	public static WebElement waitForElementPrsentWithFluentWait(By locator, int timeOut, int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
			.withTimeout(Duration.ofSeconds(timeOut))
				.withMessage(Error.TIME_OUT_WEB_ELEMENT_MSG)
					.pollingEvery(Duration.ofMillis(pollingTime))
							.ignoring(StaleElementReferenceException.class, ElementNotInteractableException.class);

		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	
	public static  Alert waitForAlertPresentWithFluentWait(int timeOut,int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(timeOut))
					.withMessage(Error.TIME_OUT_FRAME_MSG)
						.pollingEvery(Duration.ofSeconds(pollingTime))
							.ignoring(NoAlertPresentException.class);
		return wait.until(ExpectedConditions.alertIsPresent());
				
	}
	
	public static  WebDriver waitForFrametPresentWithFluentWait(By locator, int timeOut,int pollingTime) {
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(timeOut))
					.withMessage(Error.TIME_OUT_FRAME_MSG)
						.pollingEvery(Duration.ofSeconds(pollingTime))
							.ignoring(NoSuchFrameException.class);
		return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
		
}
}
