package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    public WebDriver browser;
    @BeforeMethod
    public void setup(){
         browser = new ChromeDriver();
    }
    @AfterMethod
    public void close(){
        //browser.quit();
    }
}
