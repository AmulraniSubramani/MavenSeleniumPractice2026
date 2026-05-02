package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CalenderHandling {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://seleniumpractise.blogspot.com/2016/08/how-to-handle-calendar-in-selenium.html");
		driver.findElement(By.id("datepicker")).click();
		selectFutureMonthYear("August 2026", "31");

	}

	public static void selectFutureMonthYear(String expectedMonthYear, String day) {

		if (Integer.parseInt(day) > 32) {
			System.out.println("Wrong date passed ........Please pass correct day/date");
			return;
		}
		if (expectedMonthYear.contains("February") && Integer.parseInt(day) > 29) {
			System.out.println("Wrong date passed ........Please pass correct day/date");
			return;
		}

		String actualMonthYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();
		while (!actualMonthYear.equalsIgnoreCase(expectedMonthYear)) {
			// click on next month
			driver.findElement(By.xpath("//span[text()='Next']")).click();
			actualMonthYear = driver.findElement(By.cssSelector("div.ui-datepicker-title")).getText();
		}
		selectDate(day);

	}

	public static void selectDate(String day) {
		driver.findElement(By.xpath("//a[text()='" + day + "']")).click();
	}
}
