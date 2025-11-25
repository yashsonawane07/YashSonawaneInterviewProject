package hooks;

import base.Base;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends Base {

//	 @Before
//	    public void setUp() {
//	        System.out.println("Running Before Hook...");
//	        init("https://yourwebsite.com");   // Launch browser
//	    }

	    @After
	    public void tearDown() {
	        System.out.println("Running After Hook...");
	        if (driver != null) {
	            driver.quit();                // Close browser
	        }
	    }
}
