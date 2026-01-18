package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Methods {
@Test(enabled = false)
public void hardAssert() {
//	String expected_data = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
//	String actual_data   = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
//	
//	assertEquals(actual_data, expected_data,"Both URL are not equal");
//	System.out.println("Both are equal");
//	
//	assertNotEquals(actual_data, expected_data,"Both URL are equal");
//	System.out.println("Both are not equal");
	
	int a=10, b=20;
	
//	assertTrue(a==b, "a and b are not same");
//	System.out.println("a and b are same");
	
//	assertFalse(a==b, "a and b are not same");
//	System.out.println("a and b are same");
	
	String str = "Tanmay";
//	assertNull(str,"str is not null");
//	System.out.println("str is null");
	
	assertNotNull(str,"str is null");
	System.out.println("str is not null");
	
	
	
}
@Test(enabled = false)
public void practicalHardAsset() throws InterruptedException {
	String expected_url= "https://www.myntra.com/";
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://www.myntra.com/");
	assertEquals(driver.getCurrentUrl(), expected_url, "I am not in my targeted page");
	System.out.println("I am in my targeted page");
	Actions act = new Actions(driver);

    WebElement men = driver.findElement(By.xpath("//a[@data-group='men']"));
    act.moveToElement(men).perform();
    Thread.sleep(1000);
    WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
    assertTrue(jackets.isDisplayed(),"Jacket is not visible");
    System.out.println("Jacket is visible");
    driver.quit();
	
	
}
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
    act.moveToElement(men).perform();
    Thread.sleep(1000);
    WebElement jackets = driver.findElement(By.xpath("//a[text()='Jackets' and @data-reactid='41']"));
    soft.assertTrue(jackets.isDisplayed(),"Jacket is not visible");
    System.out.println("Jacket is visible");
    driver.quit();
}

	
}
