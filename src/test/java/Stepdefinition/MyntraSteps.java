package Stepdefinition;

import Page.MyntraPageA;
import base.BaseClassA;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class MyntraSteps extends BaseClassA{

	MyntraPageA mp;
	@Given("User opens Myntra application")
	public void user_opens_myntra_application() {
        loadUrl("https://www.myntra.com/");
        maximizeWindow();
        mp = new MyntraPageA();
	}

	@When("User navigates to Beauty section")
	public void user_navigates_to_beauty_section() {
		mouseHover(mp.getBeautyMenu(),"Beauty");
	}

	@When("User selects Lipstick option")
	public void user_selects_lipstick_option() {
		clickElement(mp.getLipstick(),"Lipstick");
	}

	@When("User applies Brand filter")
	public void user_applies_brand_filter() {
		clickElement(mp.getBrand(),"Fope Brand"); 
		
		
	}
	@When("User applies colour filter")
	public void user_applies_colour_filter() {
		clickElement(mp.getcolour(),"pink");
		
		
	}
	@When("User open first Product")
	public void user_open_first_product() {
clickElement(mp.getfirst(),"first");
		
		switchToNewWindow();
	}
}
