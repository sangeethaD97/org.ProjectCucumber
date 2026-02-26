package base;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClassA {
	public static WebDriver driver;
    public static Actions action;

    public void browserLaunch() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions option = new ChromeOptions();
        option.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(option);
        action = new Actions(driver);
    }

    public void loadUrl(String url) {
        driver.get(url);
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    }

    public void closeBrowser() {
    	if(driver!=null) {
    		driver.quit();
    		driver=null;
    	}
        
    }

    public void mouseHover(WebElement element,String elementname) {
        action.moveToElement(element).perform();
        System.out.println(elementname+"-Action clicked successfully");
    }

  public void clickElement(WebElement element, String elementName) {
        try {
            waitForVisibility(element); 
            element.click();
            System.out.println(elementName + " clicked successfully");
        } catch (Exception e) {
           
        }
    }
    
    
    public void waitForVisibility(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    
    public void switchToNewWindow() {
        Set<String> allWindows = driver.getWindowHandles();
        for(String window : allWindows) {
            driver.switchTo().window(window);
        }
    }
   
    
	

}


