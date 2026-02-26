package Page;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClassA;

public class MyntraPageA {
	public MyntraPageA() {
        PageFactory.initElements(BaseClassA.driver, this);
    }

    @FindBy(xpath = "(//a[text()='Beauty'])[1]")
    private WebElement beautyMenu;

    @FindBy(xpath = "(//a[text()='Lipstick'])[1]")
    private WebElement lipstick;

    public WebElement getBeautyMenu() {
        return beautyMenu;
    }

    public WebElement getLipstick() {
        return lipstick;
    }
   @FindBy(xpath="//label[text()='FOPE']")
   private WebElement brand;
   
   public WebElement getBrand() {
	   return brand;
   }
 
   @FindBy(xpath="//label[text()='Pink']")
   private WebElement colour;
   
   public WebElement getcolour() {
	   return brand;
   }
   @FindBy(xpath="(//div[@class=\"product-sliderContainer\"])[1]")
   private WebElement first;
   
   public WebElement getfirst() {
	   return first;
   }
   
   

}
