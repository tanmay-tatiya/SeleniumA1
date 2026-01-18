package Basic;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ConfigurationAnnotation {

@BeforeSuite
public void beforeSuite() {
	
	System.out.println("This is before suite");
}

@BeforeTest
public void beforeTest() {
	
	System.out.println("This is beforeTest");
}
	
@BeforeClass
public void beforeClass() {
	
	System.out.println("This is before class");
}	
	
@BeforeMethod
public void beforeMethod() {
	
	System.out.println("This is before method");
}

@Test
public void main1() {
	
	System.out.println("This is main 1");
}

@Test
public void main2() {
	
	System.out.println("This is main 2");
}

@AfterMethod
public void afterMethod() {
	
	System.out.println("This is after method");
}

@AfterClass
public void afterClass() {
	
	System.out.println("This is after class");
}

@AfterTest
public void afterTest() {
	
	System.out.println("This is after test");
}

@AfterSuite
public void afterSuite() {
	
	System.out.println("This is after suite");
}














	
}
