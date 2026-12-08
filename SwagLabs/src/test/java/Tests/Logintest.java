package Tests;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.Loginpage;

public class Logintest {
	WebDriver driver;
@BeforeMethod
public void launch() {
	System.setProperty(
	        "webdriver.chrome.driver",
	        "C:\\Selenium\\chromedriver.exe"
	    );
	driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
}
@Test
public void verifyTitle() {
	Loginpage lp=new Loginpage(driver);
	String act=driver.getTitle();
	System.out.println(act);
	String exp="Swag Labs";
	Assert.assertEquals(act,exp);
}
@Test 
public void verifyusercanLoginwithvalidcredention() {
	Loginpage lp=new Loginpage(driver);
	lp.login( "standard_user", "secret_sauce");
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/inventory.html";
	Assert.assertEquals(act, exp);
}
@Test 
public void verifyinvalidusercannotlogin() {
	Loginpage lp=new Loginpage(driver);
	lp.login( "standard", "secret");	
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}
public void verifycannotloginwithblankfields() {
	Loginpage lp=new Loginpage(driver);
	lp.clickonlogin();
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}
@Test
public void verifycannotloginwithblankusernamefield() {
	Loginpage lp=new Loginpage(driver);
	lp.enterpassord("secret_sauce");
	lp.clickonlogin();
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}
@Test
public void verifycannotloginwithblankpasswordfield() {
	Loginpage lp=new Loginpage(driver);
	lp.enterusername("standard_user");
	lp.clickonlogin();
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}
@Test 
public void verifycannotloginwithinvalidusername() {
	Loginpage lp=new Loginpage(driver);
	lp.login( "standard", "secret_sauce");
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}
@Test 
public void verfiycannotloginwithinvalidpassword() {
	Loginpage lp=new Loginpage(driver);
	lp.login( "standard_user", "secret");
	String act=driver.getCurrentUrl();
	String exp="https://www.saucedemo.com/";
	Assert.assertEquals(act, exp);
}

}
