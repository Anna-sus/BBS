package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class LoginTest extends BaseTest {
    @Test
    public void correctLogin() {
        browser.get("https://saucedemo.com/");
        browser.findElement(By.xpath("//input[@data-test='username']")).sendKeys("standard_user");
        browser.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("secret_sause");
        browser.findElement(By.xpath("//input[@type='submit']")).click();
        String errorText = browser.findElement(By.xpath("//h3[@data-test='error']")).getText();

        assertTrue(browser.findElement(By.xpath("//h3[@data-test='error']")).isDisplayed());
        assertEquals(errorText, "Epic sadface: Username and password do not match any user in this service");
    }
}
