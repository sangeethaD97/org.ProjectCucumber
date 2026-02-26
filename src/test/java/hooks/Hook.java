package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import base.BaseClassA;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hook {
	BaseClassA base=new BaseClassA();
	
	
	@Before 
	public void initialisation (Scenario scenario) { 
	base.browserLaunch(); 
	final byte[] start = ((TakesScreenshot)base.driver).getScreenshotAs (OutputType.BYTES);
	scenario.attach(start, "image/png", "BrowserStart");
	}
@After
	
	public void CloseInstance (Scenario scenario) {  
	if (base.driver != null) {
	    final byte[] end = ((TakesScreenshot) base.driver)
	            .getScreenshotAs(OutputType.BYTES);

	    scenario.attach(end, "image/png", "BrowserEnd");

	    base.closeBrowser();
	}
	
    }

}
