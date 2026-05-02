package seleniumPractice;

public class CustomXpath {

	public static void main(String[] args) {
	
		
		/*
		 * xpath
		 * relation xpath and custom xpath
		 * //input[@name='email' and @id='input-email' and @type='text'] 
		 * //*[@id='input-email']
		 * //input[@id='input-email']
		 * //input[@id='input-email' and @name ]
		 * //input[@id='input-email' and @name and @id ]
		 * //input[@id and @name and @id ]
		 * 
		 * index concept
		 * 
		 * (//input[@type='text'])[position()=1]
		 * (//input[@type='text'])[1]
		 * (//input[@class='form-control'])[2]
		 * (//input[@class='form-control'])[position()=2]
		 * (//input[@class='form-control'])[last()]
		 * (//input[@class='form-control'])[last()-1]
		 * 
		 * (//input[starts-with(@type,'text')])[last()-1]
		 * (//input[starts-with(@id,'input')])[position()=1]
		 * 
		 * //input[starts-with(@name,'search')]
		 * (//input[starts-with(@id,'input')])[last()-1]
		 * (//input[starts-with(@id,'input')])[position()=4]
		 * 
		 * 
		 * 
		 *contains 
		 * //span[contains(text(),'Invest')]
		 * //input[contains(@id,'input-') and @name='email']
		 * //input[contains(@id,'input-') and @name='password' and @placeholder]
		 * //input[contains(@id,'input') and @name='password' and contains(@placeholder,'Password')]
		 * //a[contains(text(),'Login') and @class='list-group-item']
		 * //a[contains(text(),'Login') and @class='list-group-item' and contains(@href,'account/login')]
		 * //a[text() ='Login' and @class='list-group-item' and contains(@href,'account/login')]
		 * (//a[text() ='Login' and @class='list-group-item' or contains(@href,'account/login')])[position()=1]
		 * (//a[text() ='Login' and @class='list-group-item' or contains(@href,'account/login')])[position()=3]
		 * //div[@class='col-sm-10']/input[@name='firstname']
		 * //input[starts-with(@name,'first')] 
		 * //input[@id='input-email']/parent::div
		 * //tr/td[contains(text(),'India')]/following-sibling::td/a
		 * //td[contains(text(),'Amazon')]/preceding-sibling::td
		 * //td[contains(text(),'Selenium')]/following-sibling::td/a[contains(text(),'Know More')]
		 * //a//span[contains(text(),'Mettu Manish has accepted the VeriPromise details')]/parent::a/parent::td/preceding-sibling::td/div
		 * //a[contains(text(),'Garry.White')]/parent::td/preceding-sibling::td/input[@type='checkbox']
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 * 
		 */

	}

}
