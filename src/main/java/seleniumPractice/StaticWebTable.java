package seleniumPractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StaticWebTable {

	static WebDriver driver;

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();

		driver.get("https://www.w3schools.com/Html/html_tables.asp");

//		String beforeXpath = "//table[@id='customers']/tbody/tr[";
//		String afterXpath = "]/td[1]";
//		int rowCount = driver.findElements(By.xpath("//table[@id='customers']//tr")).size();
//		for (int row = 2; row <= rowCount; row++) {
//			String companyXpath = beforeXpath + row + afterXpath;
//			// System.out.println(companyXpath);
//			String comText = driver.findElement(By.xpath(companyXpath)).getText();
//			System.out.println(comText);
//		}
		getTableData("3");
	}
	

	public static void getTableData( String columnNumber) {  // we pass int also 
		String beforeXpath= "//table[@id='customers']/tbody/tr[";
		String afterXpath= "]/td["+columnNumber+"]"; // the format remain same
		int rowCount = driver.findElements(By.xpath("//table[@id='customers']//tr")).size();
		for (int row= 2; row <=rowCount; row++) {
			String companyXpath = beforeXpath+row+afterXpath;
			
			String comText= driver.findElement(By.xpath(companyXpath)).getText();
			System.out.println(comText);
	}

}
}
