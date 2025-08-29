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
	By course=By.id("vfb-20-2");
	By streetAddress=By.id("vfb-13-address-2");
	By city=By.id("vfb-13-city");
	By state=By.id("vfb-13-state");
	By postalcode=By.id("vfb-13-zip");
	By Country=By.id("vfb-13-country");
	By Email=By.id("vfb-14");
	By MobileNumber=By.id("vfb-19");
	By Query=By.id("vfb-23");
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
		Thread.sleep(1000);
		Gen.click();
		System.out.println("Gender: "+Gen.getAttribute("value"));
		
	}
	//Course
	public void course() throws Exception
	{
		Thread.sleep(1000);
		WebElement CourseName=driver.findElement(course);
		CourseName.click();
		System.out.println("Course Name: "+CourseName.getAttribute("value"));
	}
	//Street Address
	public void enterStreetAddress(String address) throws Exception
	{
		Thread.sleep(1000);
		WebElement StreetName=driver.findElement(streetAddress);
		StreetName.sendKeys(address);
		System.out.println("Address: "+StreetName.getAttribute("value"));
		
	}
	//City
	public void enterCity(String City) throws Exception
		{
			Thread.sleep(1000);
			WebElement CityName=driver.findElement(city);
			CityName.sendKeys(City);
			System.out.println("City: "+CityName.getAttribute("value"));
			
		}
	//State
		public void enterState(String State) throws Exception
			{
				Thread.sleep(1000);
				WebElement StateName=driver.findElement(state);
				StateName.sendKeys(State);
				System.out.println("State: "+StateName.getAttribute("value"));
				
			}
	//Postalcode
	public void enterPostalcode(String Postalcode) throws Exception
		{
			Thread.sleep(1000);
			WebElement PostalCode=driver.findElement(postalcode);
			PostalCode.sendKeys(Postalcode);
			System.out.println("PostalCode: "+PostalCode.getAttribute("value"));
					
		}
	
 // Country
	public void enterCountry(String ctry) throws InterruptedException {
  		Thread.sleep(1000);
  		WebElement c = driver.findElement(Country);
  		Select dropdown = new Select(c);
  		dropdown.selectByVisibleText(ctry);
  		System.out.println("Country : "+c.getAttribute("value"));
  		
  		
  	}
  
	//Email
	public void enterEmail(String email) throws Exception
	{
		Thread.sleep(1000);
		WebElement Mail=driver.findElement(Email);
		Mail.sendKeys(email);
		System.out.println("Email: "+Mail.getAttribute("value"));
	}
	//MobileNumber
		public void enterMobileNumber(String Mobile) throws Exception
		{
			Thread.sleep(1000);
			WebElement mobile=driver.findElement(MobileNumber);
			mobile.sendKeys(Mobile);
			System.out.println("MobileNumber: "+mobile.getAttribute("value"));
		}
		//Query
				public void enterYourQuery(String YourQuery) throws Exception
				{
					Thread.sleep(1000);
					WebElement query=driver.findElement(Query);
					query.sendKeys(YourQuery);
					System.out.println("Your Query: "+query.getAttribute("value"));
				}
	
	//Verification
	public void enterVerification(String num)
	{
		driver.findElement(Verification).sendKeys(num);
	}
	
	//submit
	public void clickSubmit() {

		driver.findElement(Submit).click();
	}
	
	public LoginForm(WebDriver driver)
	{
		this.driver=driver;

}
}
