package Pages;

import org.testng.annotations.Test;

import Task.Loginformtest;

import org.testng.annotations.BeforeTest;

import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;

public class LoginForm {
	WebDriver driver=null;
	
	By FN=By.name("vfb-5");
	By LN=By.name("vfb-7");
	By Country=By.id("vfb-13-country");
	By Email=By.id("vfb-14");
	By Verification=By.id("vfb-3");
	By Submit=By.xpath("//input[@type=\"submit\"]");
  @Test
  //FirstName
  public void enterfname(String fname)
	{
		WebElement FirstN=driver.findElement(FN);
		FirstN.sendKeys(fname);
		System.out.println("FirstName: "+FirstN.getAttribute("value"));
	}
  //Lastname
	public void enterlname(String lname)
	{
		WebElement LastN=driver.findElement(LN);
		LastN.sendKeys(lname);
		System.out.println("LastName: "+LastN.getAttribute("value"));

	}
  //Gender
	public void enterGen() throws Exception
	{
		Thread.sleep(1000);
		WebElement Gen=driver.findElement(By.xpath("//input[@name=\"vfb-31\"]"));
		Thread.sleep(2000);
		Gen.click();
		System.out.println("Gender "+Gen.getAttribute("value"));
		
	}
 // Country
	public void enterCountry(String ctry) throws InterruptedException {
  		Thread.sleep(2000);
  		WebElement c = driver.findElement(Country);
  		Select dropdown = new Select(c);
  		dropdown.selectByVisibleText(ctry);
  		System.out.println("Country "+c.getAttribute("value"));
  		
  		
  	}
  
	//Email
	public void enterEmail(String email) throws Exception
	{
		Thread.sleep(2000);
		WebElement Mail=driver.findElement(Email);
		Mail.sendKeys(email);
		System.out.println("Email: "+Mail.getAttribute("value"));
	}
	//Verification
	public void enterVerification(String num)
	{
		driver.findElement(Verification).sendKeys(num);
	}
	
	public void clickSubmit() {

		driver.findElement(Submit).click();
	}
	
	public LoginForm(WebDriver driver)
	{
		this.driver=driver;

}
}
