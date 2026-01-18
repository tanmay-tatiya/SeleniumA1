package Assignment;

import static org.testng.Assert.assertTrue;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class OrangeHrm {

@Test
public void main() throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.findElement(By.name("username")).sendKeys("Admin");
	driver.findElement(By.name("password")).sendKeys("admin123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	driver.findElement(By.xpath("//span[text()='Admin']")).click();
	driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary\"]")).click();
	driver.findElement(By.xpath("//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"]")).click();
	Actions act = new Actions(driver);
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//input[@placeholder=\"Type for hints...\"]")).sendKeys("john");
	Thread.sleep(3000);
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	driver.findElement(By.xpath("(//div[@class=\"oxd-select-text-input\"])[2]")).click();
	act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	driver.findElement(By.xpath("(//input[@autocomplete=\"off\"])[1]")).sendKeys("tanmay7");
	driver.findElement(By.xpath("(//input[@autocomplete=\"off\"])[2]")).sendKeys("Tanmay@2026");
	driver.findElement(By.xpath("(//input[@autocomplete=\"off\"])[3]")).sendKeys("Tanmay@2026");
	driver.findElement(By.xpath("//button[@class=\"oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space\"]")).click();
	Thread.sleep(3000);
// Here you should use assertion instead
	List<WebElement> element = driver.findElements(By.xpath("//div[text()='yasiruiji']"));
	assertTrue(element.size()>0,"The user is not added successfuly");
	System.out.println("User is added successfully");
	
	

	
}
	
}







//
//if(element.isEmpty()) {
//	System.out.println("The user is not added successfuly");
//}
//else {
//	System.out.println("User is added successfully");
//}
//
//

