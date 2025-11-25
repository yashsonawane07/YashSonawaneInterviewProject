package stepDefinition;

import base.Base;
import io.cucumber.java.en.Given;

public class CommonPage extends Base {
	
	@Given("User launch {string} site")
	public void user_launch_site(String url) {
	  init(url);
	}

}
