package SystemTestingBatchExecution;

import org.testng.annotations.Test;

public class Homepage {
	
	@Test(groups="smoke")
	public void tc_004(){
		System.out.println("Test case 4 (smoke) executed!");
	}
	
	@Test(groups="integration")
	public void tc_005(){
		System.out.println("Test case 5 (integration) executed!");
	}
	@Test(groups="functional")
	public void tc_006(){
		System.out.println("Test case 6 (functional) executed!");
	}
	
	
	

}
