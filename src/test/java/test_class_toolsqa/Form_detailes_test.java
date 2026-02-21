package test_class_toolsqa;

import org.testng.annotations.Test;

import base_package_toolsqa.Base_class_toolsqa;

public class Form_detailes_test extends Base_class_toolsqa{

	@Test(priority=1)
 public void entrollyourself() {
		 
		 pageobj.entrollclick();
	
	
}
	@Test(priority=2)
	public void form() {
		
		formobj.fillform();
	}
	
	
}

