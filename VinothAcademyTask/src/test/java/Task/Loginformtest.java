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
		String first = driver.getWindowHandle();
		driver.get(pr.getProperty("url1"));
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.getWindowHandle();
		driver.get(pr.getProperty("url2"));  
		driver.switchTo().window(first);
//	  
	  
	  
	  //WebDriver driver=new ChromeDriver();
//		driver.get(pr.getProperty("url"));
		
		LoginForm l=new LoginForm(driver);
		
		Thread.sleep(1000);
		l.enterfname(pr.getProperty("FN"));
		
		l.enterlname(pr.getProperty("LN"));
		Thread.sleep(2000);
		l.enterGen();
		
		l.enterCountry(pr.getProperty("Country"));
		
		l.enterEmail(pr.getProperty("Email"));
		
		l.enterVerification(pr.getProperty("Verification"));
		
		Thread.sleep(2000);
		l.clickSubmit();
		
  }
  
}
 
 