package Task;
import java.io.FileReader;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
 
 
import Pages.LoginForm;
 
public class Loginformtest {
  @Test
  public void test() throws Exception {
	  
	  WebDriver driver;
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		FileReader fr=new FileReader("C:\\Users\\muthupandi.s\\Desktop\\FinalTask\\VinothAcademyTask\\Utility\\Data.property");
		  Properties pr=new Properties();
		  pr.load(fr);
		String firsturl = driver.getWindowHandle();
		driver.get(pr.getProperty("url1"));
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.getWindowHandle();
		driver.get(pr.getProperty("url2"));  
		driver.switchTo().window(firsturl);
		
		LoginForm l=new LoginForm(driver);
		
		Thread.sleep(1000);
		l.enterfname(pr.getProperty("FN"));
		
		l.enterlname(pr.getProperty("LN"));
		Thread.sleep(1000);
		l.enterGen();
		l.course();
		l.enterStreetAddress(pr.getProperty("Street"));
		l.enterCity(pr.getProperty("City"));
		l.enterState(pr.getProperty("State"));
		l.enterPostalcode(pr.getProperty("Postalcode"));
		l.enterCountry(pr.getProperty("Country"));
		l.enterEmail(pr.getProperty("Email"));
		l.enterMobileNumber(pr.getProperty("Mobilenumber"));
		l.enterYourQuery(pr.getProperty("EnterYourQuery"));
		l.enterVerification(pr.getProperty("Verification"));
		
		Thread.sleep(3000);
		
		l.clickSubmit();
		
  }
  
}
 
 