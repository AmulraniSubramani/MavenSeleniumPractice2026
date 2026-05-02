package seleniumPractice;

import org.openqa.selenium.WebDriver;

public class AmazonTest {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BrowserUtil br= new BrowserUtil();
		br.initDriver("chrome");
		
		br.launchUrl("https://www.amazon.com");
		String title=br.getPageUrl();
		
		System.out.println("The title is:" + title);
		System.out.println(br.getPageUrl());
		
		br.closeBrowser();
	}

}
