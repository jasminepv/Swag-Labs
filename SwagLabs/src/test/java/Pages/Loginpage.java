package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Loginpage {
	WebDriver driver;
	By usernamefield=By.id("user-name");
    By passwordfield=By.id("password");
    By loginbutton=By.id("login-button");
	//By .quit();
    
    
     public Loginpage(WebDriver driver){
    	this.driver=driver;
    }
     public void login(String username,String password) {
    	 driver.findElement(usernamefield).sendKeys(username);
    	 driver.findElement(passwordfield).sendKeys(password);
    	 driver.findElement(loginbutton).click();
    	 
     }
     public void enterusername(String username) {
    	 driver.findElement(usernamefield).sendKeys(username);
     }
     public void enterpassord(String password) {
    	 driver.findElement(passwordfield).sendKeys(password);
     }
     public void clickonlogin() {
    	 driver.findElement(loginbutton).click();
     }
}


