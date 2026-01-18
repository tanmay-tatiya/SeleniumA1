package DDT;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

// To create XML, right click on class name and convert to testNG
// In that XML, add parameters
// You need to run the code form XML
// Make sure you don't add @Parameters({"browser","url"}) before creating xml as it will not contain class name then

public class FromXml {
	
public static WebDriver driver = null;
@Parameters({"browser","url"})
@Test
public void main1(String browser, String url) {
		if(browser.equalsIgnoreCase("chrome"))
		{
		driver = new ChromeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) 
		{
			driver = new EdgeDriver();
		}
		else if (browser.equalsIgnoreCase("edge")) 
		{
			driver = new FirefoxDriver();
		}
		else 
		{
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.get(url);
	}

}
