package seleniumPractice;

import org.openqa.selenium.By;

public class CSSSelector {

	public static void main(String[] args) {
	
		
		//css selector : its a locator,  not an attribute
		//id: #{id}
		//class : .className
		
		By.cssSelector("#input-firstname");
		By.cssSelector(".form-control");
		By.cssSelector("#input-firstname.form-control");
		By.cssSelector(".form-control#input-lastname");
		By.cssSelector(".TextInput__StyledInput-dZxQPg.eaGEy");
		By.cssSelector("#username.TextInput__StyledInput-dZxQPg.eaGEy");
		By.cssSelector("input#username");
		By.cssSelector("input.TextInput__StyledInput-dZxQPg.eaGEy");
		
		By.cssSelector("input[id='username']");
		By.cssSelector("input[name='firstname'][id='input-firstname']");

	}

}
