import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OTP {
    public void verifyOTP(WebDriver driver) {
        driver.get("https://practice.expandtesting.com/otp-login");
        driver.manage().window().maximize();
        driver.findElement(By.id("email")).sendKeys("practice@expandtesting.com");
        driver.findElement(By.id("btn-send-otp")).click();
    }

    @Test
    public void testValidOTP() {
        WebDriver driver = new ChromeDriver();
        verifyOTP(driver);
        driver.findElement(By.xpath("//input[@id='otp']")).sendKeys("214365");
        driver.findElement(By.xpath("//button[@id='btn-send-verify']")).click();
        WebElement successMessageElement = driver.findElement(By.id("username"));
        String actualMessage = successMessageElement.getText();
        Assert.assertEquals(actualMessage, "Hi, Guest!");
        System.out.println("The OTP code you've entered is valid.");
        driver.quit();
    }

    @Test
    public void testInvalidOTP() {
        WebDriver driver = new ChromeDriver();
        verifyOTP(driver);
        driver.findElement(By.xpath("//input[@id='otp']")).sendKeys("12365");
        driver.findElement(By.xpath("//button[@id='btn-send-verify']")).click();
        WebElement errorMessageElement = driver.findElement(By.id("otp-message"));
        String actualMessage = errorMessageElement.getText();
        Assert.assertEquals(actualMessage, "The provided OTP code is incorrect. Please check your code and try again.");
        System.out.println("The OTP code you've entered is invalid.");
        driver.quit();
    }
}
