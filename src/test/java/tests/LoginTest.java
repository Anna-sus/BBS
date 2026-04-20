package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void correctLogin(){
        driver.get("https://coffee-cart.app/");
    }
}
