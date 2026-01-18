package SystemTestingBatchExecution;

import org.testng.annotations.Test;

public class Login {

// Steps: Select the classes and then right click and testNG and convert to testNG
	
// For group:  <include name="smoke"></include> or <exclude name="smoke"></exclude>
 
	@Test(groups="smoke")
	public void tc_001(){
		System.out.println("Test case 1 (smoke) executed!");
	}
	@Test(groups="integration")
	public void tc_002(){
		System.out.println("Test case 2 (integration) executed!");
	}
	@Test(groups="functional")
	public void tc_003(){
		System.out.println("Test case 3 (functional) executed!");
	}
	
	
	
}
