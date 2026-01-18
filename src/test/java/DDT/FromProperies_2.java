package DDT;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import FileUtility.ReadFromProperties;

public class FromProperies_2 {

	public static WebDriver driver = null;
@Test
public void main() throws IOException {
		
		String browser = ReadFromProperties.readProperty("browser");
		System.out.println(browser);
		String url = ReadFromProperties.readProperty("url");
		System.out.println(url);
		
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
