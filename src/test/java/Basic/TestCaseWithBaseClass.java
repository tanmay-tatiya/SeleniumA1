package Basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import UtilityClass.DwsBase;

public class TestCaseWithBaseClass extends DwsBase {
@Test
public void main1() {
	String passData="Jwellery";
	WebElement searchField = driver.findElement(By.xpath("//input[@id=\"small-searchterms\"]"));
	searchField.sendKeys(passData);
	if(passData.equals(searchField.getAttribute("value"))) {
		System.out.println("Data is passed succesfully");
	}
	else {
		postCondition();
		System.out.println("Test case is fail");
	}
}
	
	
	
}
