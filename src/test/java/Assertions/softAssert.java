package Assertions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssert {
@Test
	public void practicalSoftAsset() throws InterruptedException{
		String expected_url= "https://www.myntra.com/";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(expected_url);
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(driver.getCurrentUrl(), expected_url, "I am not in my targeted page");
		System.out.println("I am in my targeted page");
		Actions act = new Actions(driver);
	    WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
//	    act.moveToElement(men).perform();
	    Thread.sleep(1000);
	    WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
	    soft.assertTrue(jackets.isDisplayed(),"Jacket is not visible");
	    
	    driver.quit();
	    soft.assertAll();
	}

		
}
