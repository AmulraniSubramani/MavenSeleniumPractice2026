package seleniumPractice;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExpWaitForAlert {

	static WebDriver driver;

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.findElement(By.name("proceed")).click();
		System.out.println(getTextAlert(10));

	}

	public static Alert waitJSAlert(long timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.alertIsPresent());

	}

	public static void acceptAlert(long timeout) {
		waitJSAlert(timeout).accept();
	}

	public static void dismissAlert(long timeout) {
		waitJSAlert(timeout).dismiss();
	}

	public static void sendKeysAlert(long timeout, String value) {
		waitJSAlert(timeout).sendKeys(value);
	}

	public static String getTextAlert(long timeout) {
		Alert alt = waitJSAlert(timeout);
		String text = alt.getText();
		alt.accept();
		return text;
	}

}
