import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class OTP {
    @Test
    public void test2(){
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/otp-login");
        driver.manage().window().maximize();
        driver.findElement(By.id("email")).sendKeys("practice@expandtesting.com");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.findElement(By.xpath("//button[@id='btn-send-otp']")).click();
        driver.findElement(By.xpath("//input[@id='otp']")).sendKeys("12365");
        driver.findElement(By.xpath("//button[@id='btn-send-verify']")).click();
        WebElement errorMessageElement = driver.findElement(By.id("otp-message"));
        String actualMessage = errorMessageElement.getText();
        WebElement correctCodeMessage = driver.findElement(By.id("flash"));
            Assert.assertEquals(actualMessage, "The provided OTP code is incorrect. Please check your code and try again.");
            System.out.println("The OTP code you've entered is wrong.");
        driver.quit();
    }
}
